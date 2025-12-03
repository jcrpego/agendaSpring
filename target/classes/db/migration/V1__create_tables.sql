-- ============================
-- TABELA CLIENTE
-- ============================
CREATE TABLE cliente (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255)
);

-- ============================
-- TABELA AGENDAMENTO
-- ============================
CREATE TABLE agendamento (
    id BIGSERIAL PRIMARY KEY,
    data DATE NOT NULL,
    servico VARCHAR(255) NOT NULL,

    cliente_id BIGINT,
    CONSTRAINT fk_agendamento_cliente
        FOREIGN KEY (cliente_id)
            REFERENCES cliente(id)
            ON DELETE SET NULL
);
