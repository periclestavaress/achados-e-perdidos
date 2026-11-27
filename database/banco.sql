CREATE DATABASE IF NOT EXISTS achados_perdidos;

USE achados_perdidos;

CREATE TABLE IF NOT EXISTS responsavel (
                                           id INT AUTO_INCREMENT PRIMARY KEY,
                                           nome VARCHAR(100) NOT NULL,
    telefone VARCHAR(20) NOT NULL,
    email VARCHAR(120) NOT NULL
    );

CREATE TABLE IF NOT EXISTS objeto (
                                      id INT AUTO_INCREMENT PRIMARY KEY,
                                      nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255),
    categoria VARCHAR(60) NOT NULL,
    local_encontrado VARCHAR(150) NOT NULL,
    responsavel_id INT NOT NULL,
    tipo VARCHAR(20) NOT NULL DEFAULT 'ENCONTRADO',
    FOREIGN KEY (responsavel_id) REFERENCES responsavel(id)
    );