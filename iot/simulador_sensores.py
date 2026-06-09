#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
============================================================
 SENTINELA · Simulador de Sensores IoT  (Parte 6 da GS)
============================================================

O QUE É
    Simula dispositivos IoT de campo que monitoram variáveis físicas e
    enviam as leituras para a API do Sentinela. É uma simulação por software
    (sem hardware), gerando dados realistas a cada ciclo.

QUAIS SENSORES E O QUE MEDEM
    - nivel_agua   (%)    → nível do rio/reservatório. Limiar crítico: > 75%
    - fumaca       (ppm)  → concentração de fumaça/CO₂.  Limiar crítico: > 400 ppm
    - precipitacao (mm/h) → intensidade da chuva.        Limiar crítico: > 50 mm/h

COMO INFLUENCIA O SISTEMA
    Cada leitura é enviada para  PATCH /api/sensores/{id}/leitura?valor=V
    (a API atualiza `ultimoValor` e `lidoEm` do sensor). Esses valores
    alimentam o PAINEL DE MONITORAMENTO do app mobile (tela Mapa:
    "Nível água / Chuva / Qualidade do ar"). Quando uma leitura ultrapassa
    o limiar crítico, o simulador marca a leitura como `critico=true` e
    registra um ALERTA — o mesmo gatilho que dispararia um alerta no painel.

USO
    python3 simulador_sensores.py                  # envia para a API local
    python3 simulador_sensores.py --offline        # só gera os JSONs (sem API)
    python3 simulador_sensores.py --ciclos 10 --intervalo 3
"""

import argparse
import json
import random
import time
import urllib.error
import urllib.request
from datetime import datetime

# Sensores monitorados. 'base' = leitura típica; 'limiar' = nível crítico;
# 'max' = teto físico do sensor. Os limiares espelham a consulta Q4 do banco.
SENSORES = [
    {"id": 1, "tipo": "nivel_agua",   "unidade": "%",    "base": 55.0, "limiar": 75.0,  "max": 100.0},
    {"id": 2, "tipo": "fumaca",       "unidade": "ppm",  "base": 280.0, "limiar": 400.0, "max": 800.0},
    {"id": 3, "tipo": "precipitacao", "unidade": "mm/h", "base": 30.0, "limiar": 50.0,  "max": 90.0},
]


def gerar_valor(sensor):
    """Gera uma leitura: ~30% das vezes simula um pico (pode estourar o limiar)."""
    if random.random() < 0.3:
        valor = random.uniform(sensor["limiar"], sensor["max"])
    else:
        valor = random.uniform(sensor["base"] * 0.6, sensor["limiar"])
    return round(valor, 1)


def enviar_para_api(url, sensor_id, valor):
    """Envia a leitura para a API (PATCH). Retorna o status HTTP."""
    endpoint = f"{url}/api/sensores/{sensor_id}/leitura?valor={valor}"
    req = urllib.request.Request(endpoint, method="PATCH")
    with urllib.request.urlopen(req, timeout=5) as resp:
        return resp.status


def main():
    parser = argparse.ArgumentParser(description="Simulador de sensores IoT do Sentinela")
    parser.add_argument("--url", default="http://localhost:8080", help="URL base da API")
    parser.add_argument("--ciclos", type=int, default=5, help="quantidade de ciclos de leitura")
    parser.add_argument("--intervalo", type=float, default=2.0, help="segundos entre ciclos")
    parser.add_argument("--offline", action="store_true", help="não envia para a API, só gera JSON")
    parser.add_argument("--saida", default="leituras.json", help="arquivo JSON com todas as leituras")
    args = parser.parse_args()

    destino = "OFFLINE (apenas JSON)" if args.offline else args.url
    print("=" * 60)
    print(" SENTINELA · Simulador de Sensores IoT")
    print(f" Destino: {destino}")
    print(f" Ciclos: {args.ciclos} · Intervalo: {args.intervalo}s")
    print("=" * 60)

    historico = []

    for ciclo in range(1, args.ciclos + 1):
        print(f"\n--- Ciclo {ciclo}/{args.ciclos} · {datetime.now():%H:%M:%S} ---")

        for sensor in SENSORES:
            valor = gerar_valor(sensor)
            critico = valor > sensor["limiar"]

            leitura = {
                "sensorId": sensor["id"],
                "tipo": sensor["tipo"],
                "valor": valor,
                "unidade": sensor["unidade"],
                "lido_em": datetime.now().isoformat(timespec="seconds"),
                "critico": critico,
            }

            resultado = "JSON"
            if not args.offline:
                try:
                    status = enviar_para_api(args.url, sensor["id"], valor)
                    resultado = f"API {status}"
                except urllib.error.URLError as e:
                    resultado = f"API indisponível ({e.reason})"

            tag = "CRÍTICO" if critico else "normal "
            print(f"  [{tag}] {sensor['tipo']:<12} {valor:>6} {sensor['unidade']:<4} → {resultado}")

            if critico:
                print(f"      ⚠ ALERTA: {sensor['tipo']} ultrapassou "
                      f"{sensor['limiar']}{sensor['unidade']} → alerta gerado no painel")

            historico.append(leitura)

        if ciclo < args.ciclos:
            time.sleep(args.intervalo)

    # Salva todas as leituras como evidência (JSON exigido na Parte 6).
    with open(args.saida, "w", encoding="utf-8") as f:
        json.dump(historico, f, ensure_ascii=False, indent=2)

    criticas = sum(1 for l in historico if l["critico"])
    print(f"\n{'=' * 60}")
    print(f" {len(historico)} leituras geradas · {criticas} críticas")
    print(f" Leituras salvas em: {args.saida}")
    print("=" * 60)


if __name__ == "__main__":
    main()
