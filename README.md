# Achados e Perdidos

## Sobre o projeto

Este projeto foi desenvolvido com o objetivo de criar um sistema simples para o gerenciamento de objetos perdidos e encontrados.

Através dele, é possível cadastrar responsáveis, registrar objetos perdidos ou encontrados, visualizar os registros, atualizar informações e excluir cadastros.

O sistema também possui integração com a API ViaCEP, que permite consultar o endereço através do CEP informado.

## Tecnologias utilizadas

- Java
- MySQL
- Maven
- JDBC
- Gson
- Dotenv
- API ViaCEP

## Funcionalidades

**Responsáveis:**
- Cadastrar;
- Listar;
- Atualizar;
- Excluir.

**Objetos:**
- Cadastrar objeto perdido;
- Cadastrar objeto encontrado;
- Listar objetos;
- Atualizar;
- Excluir.

## Como executar

1. Ter o Java e o MySQL instalados.
2. Abrir o arquivo `database/banco.sql` no MySQL Workbench e executar o script.
3. Criar um arquivo `.env` na pasta principal do projeto, utilizando o `.env.example` como modelo.
4. Preencher os dados de conexão com o MySQL.
5. Abrir o projeto na IDE e executar a classe `Main.java`.

## Banco de dados

O projeto utiliza o MySQL para armazenar os dados de duas entidades: `Responsavel` e `Objeto`.

Um responsável pode estar associado a vários objetos cadastrados.

## API utilizada

ViaCEP: https://viacep.com.br/

A API é utilizada para buscar o endereço correspondente ao CEP informado durante o cadastro de um objeto.

## Desenvolvedor

Pericles Tavares

Projeto desenvolvido para a disciplina de Programação Orientada a Objetos.