# Sistema de Estacionamento
Cadastro de produtos com **Java**, **Swing** e **MySQL**, desenvolvido no curso Técnico em Desenvolvimento de Sistemas do SENAI.

O sistema cadastra, lista, altera, exclui e busca Informações de um estacionamento (Id, Nome, Veículo, Pátio, Estacionamento),
pelo Terminal (`MenuEstacionamento`) ou por uma janela (`TelaEstacionamento`).

## Tecnologias
- Java (JDK 25) e Visual Studio Code
- MySQL 9 e MySQL Workbench
- MySQL Connector/J 26.10.0 (pasta `lib`)

## Como Executar 
1. No MySQL workbench, execute o script `SQL_estacionamento.sql`.
2. Crie o arquivo `db.properties` e coloque as informações do seu MySQL.
3. Abra a pasta do projeto no VS Code.
4. Execute `TesteConexao.java` para conferir a conexao e depois `TelaEstacionamento.java` ou `MenuEstacionamento.java`.

## Autor

Matheus de Carvalho Bueno - [github.com/matheus-c-bueno] 
Mathias Serpa - [github.com/mathiasserpa-max]
