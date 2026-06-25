-- DROP DATABASE bd;

SET NAMES utf8mb4 COLLATE utf8mb4_0900_ai_ci;
SET character_set_client = utf8mb4;
SET character_set_connection = utf8mb4;
SET character_set_results = utf8mb4;

CREATE DATABASE IF NOT EXISTS bd
CHARACTER SET utf8mb4
COLLATE utf8mb4_0900_ai_ci;

USE bd;

CREATE TABLE cliente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(45) NOT NULL,
    descricao VARCHAR(90),
    dt_nasc DATE,
    telefone CHAR(13) NOT NULL UNIQUE,
    pf TINYINT NOT NULL,
    tipo TINYINT NOT NULL,
    documento VARCHAR(14) UNIQUE,
    email VARCHAR(45) UNIQUE,
    dt_ultima_compra DATETIME,
    dt_cadastro DATETIME NOT NULL
) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;

CREATE TABLE mensagem (
    id INT AUTO_INCREMENT PRIMARY KEY,
    texto VARCHAR(45) NOT NULL,
    imagem VARCHAR(90),
    tipo VARCHAR(45) NOT NULL,
    dt_evento DATE
) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;

CREATE TABLE envio (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cliente_id INT,
    mensagem_id INT,
    dt_hora DATETIME NOT NULL,
    CONSTRAINT fk_envio_cliente
        FOREIGN KEY (cliente_id)
        REFERENCES cliente(id),
    CONSTRAINT fk_envio_mensagem
        FOREIGN KEY (mensagem_id)
        REFERENCES mensagem(id)
) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;

INSERT INTO cliente (nome, descricao, dt_nasc, telefone, pf, tipo, documento, email, dt_ultima_compra, dt_cadastro) VALUES
('João da Silva', 'Cliente VIP', '1985-06-15', '+5511999999999', 1, 1, '123.456.789-00', 'joao.silva@email.com', '2023-01-01 10:00:00', '2023-01-01 10:00:00');

INSERT INTO mensagem (texto, imagem, tipo, dt_evento) VALUES
('Promoção especial para clientes VIP!', 'promo_vip.jpg', 'promoção', '2023-01-10'),
('Feliz aniversário! Aproveite um desconto exclusivo.', 'aniversario.jpg', 'aniversário', '2023-02-20');