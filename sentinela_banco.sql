-- ============================================================
--  SENTINELA — Sistema de Prevenção de Desastres
--  Modelo Relacional · PostgreSQL
-- ============================================================


-- ============================================================
--  1. TABELAS PRINCIPAIS
-- ============================================================

CREATE TABLE ocorrencia (
    id              SERIAL          PRIMARY KEY,
    tipo            VARCHAR(50)     NOT NULL CHECK (tipo IN ('enchente', 'deslizamento', 'incendio', 'tempestade')),
    nivel_risco     VARCHAR(20)     NOT NULL CHECK (nivel_risco IN ('baixo', 'medio', 'alto', 'critico')),
    descricao       TEXT,
    latitude        DECIMAL(9,6)    NOT NULL,
    longitude       DECIMAL(9,6)    NOT NULL,
    bairro          VARCHAR(100),
    cidade          VARCHAR(100)    NOT NULL,
    status          VARCHAR(20)     NOT NULL DEFAULT 'ativa' CHECK (status IN ('ativa', 'monitorando', 'encerrada')),
    registrada_em   TIMESTAMP       NOT NULL DEFAULT NOW(),
    encerrada_em    TIMESTAMP
);

-- -------------------------------------------------------

CREATE TABLE abrigo (
    id              SERIAL          PRIMARY KEY,
    nome            VARCHAR(150)    NOT NULL,
    endereco        VARCHAR(255)    NOT NULL,
    bairro          VARCHAR(100),
    cidade          VARCHAR(100)    NOT NULL,
    latitude        DECIMAL(9,6),
    longitude       DECIMAL(9,6),
    capacidade_max  INTEGER         NOT NULL CHECK (capacidade_max > 0),
    ocupacao_atual  INTEGER         NOT NULL DEFAULT 0 CHECK (ocupacao_atual >= 0),
    status          VARCHAR(20)     NOT NULL DEFAULT 'aberto' CHECK (status IN ('aberto', 'lotado', 'fechado')),
    fk_ocorrencia   INTEGER         REFERENCES ocorrencia(id) ON DELETE SET NULL,
    aberto_em       TIMESTAMP       NOT NULL DEFAULT NOW(),
    CONSTRAINT chk_ocupacao CHECK (ocupacao_atual <= capacidade_max)
);

-- -------------------------------------------------------

CREATE TABLE pessoa_afetada (
    id              SERIAL          PRIMARY KEY,
    nome            VARCHAR(150)    NOT NULL,
    cpf             VARCHAR(14)     UNIQUE,
    telefone        VARCHAR(20),
    data_nascimento DATE,
    vulnerabilidade VARCHAR(50)     CHECK (vulnerabilidade IN ('idoso', 'crianca', 'deficiencia', 'gestante', 'nenhuma')),
    observacoes     TEXT,
    fk_abrigo       INTEGER         REFERENCES abrigo(id) ON DELETE SET NULL,
    cadastrada_em   TIMESTAMP       NOT NULL DEFAULT NOW()
);

-- -------------------------------------------------------

CREATE TABLE voluntario (
    id              SERIAL          PRIMARY KEY,
    nome            VARCHAR(150)    NOT NULL,
    cpf             VARCHAR(14)     UNIQUE,
    telefone        VARCHAR(20)     NOT NULL,
    habilidade      VARCHAR(100)    NOT NULL,
    disponibilidade VARCHAR(20)     NOT NULL DEFAULT 'disponivel' CHECK (disponibilidade IN ('disponivel', 'em_campo', 'indisponivel')),
    cadastrado_em   TIMESTAMP       NOT NULL DEFAULT NOW()
);

-- tabela pivot: voluntário ↔ ocorrência (N:M)
CREATE TABLE voluntario_ocorrencia (
    fk_voluntario   INTEGER         NOT NULL REFERENCES voluntario(id) ON DELETE CASCADE,
    fk_ocorrencia   INTEGER         NOT NULL REFERENCES ocorrencia(id) ON DELETE CASCADE,
    alocado_em      TIMESTAMP       NOT NULL DEFAULT NOW(),
    PRIMARY KEY (fk_voluntario, fk_ocorrencia)
);

-- -------------------------------------------------------

CREATE TABLE sensor_iot (
    id              SERIAL          PRIMARY KEY,
    tipo            VARCHAR(50)     NOT NULL CHECK (tipo IN ('nivel_agua', 'fumaca', 'precipitacao', 'temperatura')),
    descricao       VARCHAR(200),
    latitude        DECIMAL(9,6)    NOT NULL,
    longitude       DECIMAL(9,6)    NOT NULL,
    bairro          VARCHAR(100),
    ativo           BOOLEAN         NOT NULL DEFAULT TRUE,
    ultimo_valor    DECIMAL(10,3),
    unidade         VARCHAR(20),
    lido_em         TIMESTAMP,
    fk_ocorrencia   INTEGER         REFERENCES ocorrencia(id) ON DELETE SET NULL,
    instalado_em    TIMESTAMP       NOT NULL DEFAULT NOW()
);

-- -------------------------------------------------------

CREATE TABLE alerta (
    id              SERIAL          PRIMARY KEY,
    mensagem        TEXT            NOT NULL,
    severidade      VARCHAR(20)     NOT NULL CHECK (severidade IN ('informativo', 'atencao', 'critico')),
    canal           VARCHAR(30)     NOT NULL CHECK (canal IN ('push', 'sms', 'satelite', 'sirene')),
    enviado         BOOLEAN         NOT NULL DEFAULT FALSE,
    enviado_em      TIMESTAMP,
    fk_ocorrencia   INTEGER         NOT NULL REFERENCES ocorrencia(id) ON DELETE CASCADE,
    fk_sensor       INTEGER         REFERENCES sensor_iot(id) ON DELETE SET NULL,
    criado_em       TIMESTAMP       NOT NULL DEFAULT NOW()
);

-- -------------------------------------------------------

CREATE TABLE usuario (
    id              SERIAL          PRIMARY KEY,
    nome            VARCHAR(150)    NOT NULL,
    email           VARCHAR(200)    NOT NULL UNIQUE,
    senha_hash      VARCHAR(255)    NOT NULL,   -- BCrypt
    perfil          VARCHAR(20)     NOT NULL DEFAULT 'operador' CHECK (perfil IN ('admin', 'operador', 'visualizador')),
    ativo           BOOLEAN         NOT NULL DEFAULT TRUE,
    criado_em       TIMESTAMP       NOT NULL DEFAULT NOW()
);


-- ============================================================
--  2. ÍNDICES
-- ============================================================

CREATE INDEX idx_ocorrencia_status        ON ocorrencia(status);
CREATE INDEX idx_ocorrencia_nivel_risco   ON ocorrencia(nivel_risco);
CREATE INDEX idx_abrigo_status            ON abrigo(status);
CREATE INDEX idx_pessoa_abrigo            ON pessoa_afetada(fk_abrigo);
CREATE INDEX idx_sensor_tipo              ON sensor_iot(tipo);
CREATE INDEX idx_alerta_ocorrencia        ON alerta(fk_ocorrencia);
CREATE INDEX idx_alerta_enviado           ON alerta(enviado);


-- ============================================================
--  3. DADOS DE EXEMPLO
-- ============================================================

INSERT INTO ocorrencia (tipo, nivel_risco, descricao, latitude, longitude, bairro, cidade, status)
VALUES
    ('enchente',      'critico', 'Rio transbordou após 80mm de chuva em 2h', -23.5932, -46.5838, 'Ipiranga',      'São Paulo',  'ativa'),
    ('deslizamento',  'alto',    'Talude instável após chuva acumulada',       -23.9580, -46.3340, 'Morro do Abrigo', 'São Sebastião', 'ativa'),
    ('incendio',      'critico', 'Fumaça detectada em galpão industrial',      -23.5475, -46.6361, 'Mooca',         'São Paulo',  'ativa'),
    ('tempestade',    'medio',   'Ventos de 80km/h previstos para as 18h',     -30.0346, -51.2177, 'Centro',        'Porto Alegre', 'monitorando');

INSERT INTO abrigo (nome, endereco, bairro, cidade, capacidade_max, ocupacao_atual, status, fk_ocorrencia)
VALUES
    ('Ginásio Municipal Ipiranga',    'Rua Bom Pastor, 822',    'Ipiranga',    'São Paulo',    400, 340, 'aberto',  1),
    ('EMEF Santos Dumont',            'Av. Bresser, 1900',       'Mooca',       'São Paulo',    250, 105, 'aberto',  3),
    ('Centro Comunitário V. Prudente','Rua Carneiro Leão, 55',   'V. Prudente', 'São Paulo',    200, 196, 'aberto',  1),
    ('CEU Navegantes',                'Rua Luís Gama, 100',      'Navegantes',  'Porto Alegre', 500,  90, 'aberto',  4);

INSERT INTO pessoa_afetada (nome, cpf, telefone, data_nascimento, vulnerabilidade, fk_abrigo)
VALUES
    ('Maria Souza',      '111.222.333-44', '11 91234-5678', '1951-04-12', 'idoso',      1),
    ('João Lima',        '222.333.444-55', '11 99876-5432', '2018-08-30', 'crianca',    1),
    ('Ana Paula Costa',  '333.444.555-66', '11 93456-7890', '1990-11-05', 'gestante',   2),
    ('Carlos Ferreira',  '444.555.666-77', '11 92345-6789', '1978-02-20', 'nenhuma',    3),
    ('Lucia Mendes',     '555.666.777-88', '51 98765-4321', '1965-07-15', 'deficiencia', 4);

INSERT INTO voluntario (nome, cpf, telefone, habilidade, disponibilidade)
VALUES
    ('Pedro Alves',    '666.777.888-99', '11 91111-2222', 'Primeiros Socorros', 'disponivel'),
    ('Fernanda Rocha', '777.888.999-00', '11 93333-4444', 'Resgate Aquático',   'em_campo'),
    ('Marcos Dias',    '888.999.000-11', '51 95555-6666', 'Logística e Abrigo', 'disponivel');

INSERT INTO voluntario_ocorrencia (fk_voluntario, fk_ocorrencia)
VALUES (1, 1), (2, 1), (3, 4);

INSERT INTO sensor_iot (tipo, descricao, latitude, longitude, bairro, ultimo_valor, unidade, lido_em, fk_ocorrencia)
VALUES
    ('nivel_agua',    'Sensor no Rio Tamanduateí',   -23.5932, -46.5838, 'Ipiranga',  83.0, '%',    NOW(), 1),
    ('precipitacao',  'Pluviômetro Serra do Mar',    -23.9580, -46.3340, 'Morro do Abrigo', 62.5, 'mm/h', NOW(), 2),
    ('fumaca',        'Detector CO2 área industrial', -23.5475, -46.6361, 'Mooca',    430.0, 'ppm',  NOW(), 3),
    ('temperatura',   'Sensor térmico zona sul',     -23.6200, -46.6300, 'Jabaquara',  38.2, '°C',   NOW(), NULL);

INSERT INTO alerta (mensagem, severidade, canal, enviado, enviado_em, fk_ocorrencia, fk_sensor)
VALUES
    ('Nível do rio em 83%. Evacuação recomendada em raio de 500m.',  'critico',    'satelite', TRUE,  NOW() - INTERVAL '10 min', 1, 1),
    ('Precipitação em 62mm/h. Risco de deslizamento elevado.',       'critico',    'sms',      TRUE,  NOW() - INTERVAL '20 min', 2, 2),
    ('CO₂ em 430ppm na Mooca. Bombeiros acionados.',                 'atencao',    'push',     TRUE,  NOW() - INTERVAL '30 min', 3, 3),
    ('Abrigo V. Prudente com 98% de ocupação. Redirecionar.',        'atencao',    'push',     FALSE, NULL,                       1, NULL);

INSERT INTO usuario (nome, email, senha_hash, perfil)
VALUES
    ('Admin Sentinela',  'admin@sentinela.app',    '$2b$12$HASH_EXEMPLO_ADMIN',    'admin'),
    ('Operador SP',      'operador@sentinela.app', '$2b$12$HASH_EXEMPLO_OPERADOR', 'operador');


-- ============================================================
--  4. CONSULTAS DE SIMULAÇÃO
-- ============================================================

-- [Q1] Listar ocorrências ativas por nível de risco (mais críticas primeiro)
SELECT
    id,
    tipo,
    nivel_risco,
    bairro,
    cidade,
    status,
    registrada_em
FROM ocorrencia
WHERE status = 'ativa'
ORDER BY
    CASE nivel_risco
        WHEN 'critico' THEN 1
        WHEN 'alto'    THEN 2
        WHEN 'medio'   THEN 3
        ELSE 4
    END;

-- [Q2] Buscar todas as pessoas em um abrigo específico
SELECT
    p.nome,
    p.telefone,
    p.vulnerabilidade,
    a.nome      AS abrigo,
    a.bairro
FROM pessoa_afetada p
INNER JOIN abrigo a ON p.fk_abrigo = a.id
WHERE a.id = 1
ORDER BY p.vulnerabilidade;

-- [Q3] Abrigos com mais de 80% de ocupação (atenção urgente)
SELECT
    nome,
    bairro,
    cidade,
    ocupacao_atual,
    capacidade_max,
    ROUND((ocupacao_atual::DECIMAL / capacidade_max) * 100, 1) AS percentual,
    status
FROM abrigo
WHERE (ocupacao_atual::DECIMAL / capacidade_max) >= 0.80
ORDER BY percentual DESC;

-- [Q4] Sensores que ultrapassaram limiar crítico
SELECT
    s.id,
    s.tipo,
    s.ultimo_valor,
    s.unidade,
    s.bairro,
    s.lido_em,
    o.tipo          AS ocorrencia_tipo,
    o.nivel_risco
FROM sensor_iot s
LEFT JOIN ocorrencia o ON s.fk_ocorrencia = o.id
WHERE
    (s.tipo = 'nivel_agua'   AND s.ultimo_valor > 75)  OR
    (s.tipo = 'fumaca'       AND s.ultimo_valor > 400) OR
    (s.tipo = 'precipitacao' AND s.ultimo_valor > 50)
ORDER BY s.lido_em DESC;

-- [Q5] Alertas críticos ainda não enviados
SELECT
    a.id,
    a.mensagem,
    a.severidade,
    a.canal,
    a.criado_em,
    o.cidade,
    o.bairro
FROM alerta a
INNER JOIN ocorrencia o ON a.fk_ocorrencia = o.id
WHERE a.enviado = FALSE
  AND a.severidade = 'critico'
ORDER BY a.criado_em ASC;

-- [Q6] Voluntários disponíveis e suas ocorrências ativas
SELECT
    v.nome,
    v.habilidade,
    v.disponibilidade,
    o.tipo          AS ocorrencia_tipo,
    o.nivel_risco,
    o.bairro
FROM voluntario v
LEFT JOIN voluntario_ocorrencia vo ON v.id = vo.fk_voluntario
LEFT JOIN ocorrencia o             ON vo.fk_ocorrencia = o.id
WHERE v.disponibilidade = 'disponivel'
ORDER BY v.nome;

-- [Q7] Contagem de pessoas por abrigo com taxa de ocupação
SELECT
    a.nome,
    a.cidade,
    COUNT(p.id)     AS pessoas_cadastradas,
    a.ocupacao_atual,
    a.capacidade_max,
    a.status
FROM abrigo a
LEFT JOIN pessoa_afetada p ON p.fk_abrigo = a.id
GROUP BY a.id
ORDER BY a.ocupacao_atual DESC;

