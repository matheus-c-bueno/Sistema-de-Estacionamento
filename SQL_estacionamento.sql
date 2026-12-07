CREATE DATABASE IF NOT EXISTS estacionamento_banco;

USE estacionamento_banco;

CREATE TABLE IF NOT EXISTS estacionamento (
    id int not null auto_increment,
    nome varchar(150) not null,
    veiculo varchar(150) not null,
    patio varchar(150) not null,
    estacionamento varchar(150) not null,
    primary key (id)
);

INSERT INTO estacionamento(nome, veiculo, patio, estacionamento) VALUES 
('Felipe Rocha', 'Honda Civic cinza', 'Pátio Central Correia Pinto', '233');

SELECT * FROM estacionamento;