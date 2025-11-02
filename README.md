#  Projeto Concessionária 🚗

![Tecnologia: Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)

![Status: Em Desenvolvimento](https://img.shields.io/badge/Status-Em%20Desenvolvimento-yellow)
 
## 📖 Sobre o Projeto

Este projeto é um sistema de gerenciamento de concessionária de veículos, desenvolvido inicialmente como um trabalho para a faculdade de Análise e Desenvolvimento de Sistemas.

Atualmente, ele funciona como uma **aplicação de console (Back-End)**, contendo as principais regras de negócio. O objetivo é usá-lo como a fundação para uma aplicação Web completa.

## 🚀 Roadmap

O grande objetivo deste projeto é transformá-lo em uma aplicação Full Stack, servindo como um item de portfólio robusto.

-   [ ] **Migração para API REST:** Reestruturar o código atual para uma arquitetura de API RESTful (provavelmente usando Spring Boot).
-   [ ] **Banco de Dados:** Implementar um banco de dados relacional (como PostgreSQL) para persistir os dados de forma profissional.
-   [ ] **Desenvolvimento do Front-End:** **(Foco principal)** Criar uma interface de usuário (UI) moderna e responsiva em **React** ou **Angular** para consumir a API.
-   [ ] **Autenticação:** Adicionar um sistema de login e perfis (vendedor, gerente) usando JWT (JSON Web Tokens).


## ⚙️ Funcionalidades (Versão Console Atual)

Mesmo como uma aplicação de console, o sistema já implementa as seguintes regras de negócio:

* **Gerenciamento de Veículos:**
    * Cadastro de novos veículos (Carros e Motos).
    * Listagem de todos os veículos em estoque.
    * Atualização de informações de um veículo.
    * Exclusão de veículos.
* **Gerenciamento de Clientes:**
    * Cadastro, atualização e consulta de clientes.
* **Processo de Venda:**
    * Registro de novas vendas, vinculando um veículo a um cliente.
    * Geração de relatórios de vendas.


## 🛠️ Tecnologias Utilizadas (Versão Atual)

* **Java:** Linguagem principal para toda a lógica de negócio e estrutura do console.
* **Programação Orientada a Objetos (POO):** O projeto é estruturado em classes, objetos, herança e polimorfismo.


## 🏁 Como Executar (Versão Console)

Como este é um projeto Java de console, você pode executá-lo em qualquer IDE Java (como IntelliJ IDEA, Eclipse) ou diretamente pelo terminal.

1.  Clone este repositório:
    ```bash
    git clone [https://github.com/mndjordao/Projeto-Concessionaria.git](https://github.com/mndjordao/Projeto-Concessionaria.git)
    ```
2.  Navegue até a pasta do projeto:
    ```bash
    cd Projeto-Concessionaria
    ```
3.  Abra o projeto na sua IDE Java preferida.
4.  Encontre a classe principal (que contém o método `public static void main(String[] args)`) e execute-a.
