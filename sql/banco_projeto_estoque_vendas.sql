CREATE DATABASE IF NOT EXISTS projeto_estoque_vendas
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE projeto_estoque_vendas;

CREATE TABLE IF NOT EXISTS usuarios (
  id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(120) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  senha VARCHAR(255) NOT NULL,
  nivel VARCHAR(30) NOT NULL DEFAULT 'OPERADOR',
  permissao_produtos TINYINT(1) NOT NULL DEFAULT 0,
  permissao_clientes TINYINT(1) NOT NULL DEFAULT 0,
  permissao_vendas TINYINT(1) NOT NULL DEFAULT 1,
  permissao_usuarios TINYINT(1) NOT NULL DEFAULT 0
);
CREATE TABLE IF NOT EXISTS clientes (
  id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(120) NOT NULL,
  cpf VARCHAR(20) NOT NULL UNIQUE,
  telefone VARCHAR(30) NULL
);
CREATE TABLE IF NOT EXISTS produtos (
  id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(120) NOT NULL,
  preco DECIMAL(10,2) NOT NULL,
  quantidade_estoque INT NOT NULL DEFAULT 0
);
CREATE TABLE IF NOT EXISTS vendas (
  id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  cliente_id INT NOT NULL,
  usuario_id INT NOT NULL,
  data_venda TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  valor_total DECIMAL(12,2) NOT NULL,
  CONSTRAINT fk_vendas_cliente FOREIGN KEY (cliente_id) REFERENCES clientes(id),
  CONSTRAINT fk_vendas_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);
CREATE TABLE IF NOT EXISTS itens_venda (
  id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  venda_id INT NOT NULL,
  produto_id INT NOT NULL,
  quantidade INT NOT NULL,
  preco_unitario DECIMAL(10,2) NOT NULL,
  subtotal DECIMAL(12,2) NOT NULL,
  CONSTRAINT fk_itens_venda FOREIGN KEY (venda_id) REFERENCES vendas(id),
  CONSTRAINT fk_itens_produto FOREIGN KEY (produto_id) REFERENCES produtos(id)
);

-- Cria o administrador inicial somente se ainda nao existir.
INSERT INTO usuarios (nome,email,senha,nivel,permissao_produtos,permissao_clientes,permissao_vendas,permissao_usuarios)
SELECT 'Administrador','admin@sistema.com','123456','ADMIN',1,1,1,1
WHERE NOT EXISTS (SELECT 1 FROM usuarios WHERE email='admin@sistema.com');
