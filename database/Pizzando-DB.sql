DROP TABLE IF EXISTS PRODUTO;
DROP TABLE IF EXISTS PEDIDOS;
DROP TABLE IF EXISTS USUARIO;

CREATE TABLE USUARIO (
	EMAIL VARCHAR(50) PRIMARY KEY,
	SENHA VARCHAR(50) NOT NULL,
	CONSTRAINT CheckSenha CHECK (SENHA NOT LIKE '% %' AND SENHA <> ''),
	CONSTRAINT CheckEmail CHECK (EMAIL NOT LIKE '% %' AND EMAIL <> '')
);

CREATE TABLE PRODUTO (
	IDPRODUTO SERIAL PRIMARY KEY,
	NOME VARCHAR(50),
	PRECO NUMERIC(10,2)
);

CREATE TABLE PEDIDOS (
	IDPEDIDO SERIAL PRIMARY KEY,
	TOTAL NUMERIC(10,2),
	EMAIL VARCHAR(50),
	ENDERECO VARCHAR(50) NOT NULL,
	CONSTRAINT FK_EMAIL FOREIGN KEY (EMAIL) REFERENCES USUARIO(EMAIL)
);

INSERT INTO PRODUTO (NOME, PRECO) 
VALUES
    ('Pizza de calabresa', 20.00),
    ('Pizza de mussarela', 25.00),
    ('Pizza de frango com catupiry', 30.00),
    ('Pizza de quatro queijos', 32.00),
    ('Pizza portuguesa', 28.00),
    ('Pizza de bacon', 30.00),
    ('Pizza de chocolate', 27.00),
    ('Coca-Cola 2L', 12.00),
    ('Coca-Cola lata', 6.00),
    ('Guarana Antarctica 2L', 10.00),
    ('Guarana Antarctica lata', 5.00),
    ('Fanta Laranja 2L', 10.00),
    ('Sprite lata', 5.00),
    ('Suco de laranja 500ml', 7.00),
    ('Água mineral 500ml', 3.00);

CREATE OR REPLACE FUNCTION cadastrar_usuario (Pemail VARCHAR(50), Psenha VARCHAR(50))
RETURNS void AS
$$
BEGIN
	INSERT INTO USUARIO(EMAIL, SENHA)
	VALUES (Pemail, Psenha);
END;
$$ LANGUAGE 'plpgsql';

SELECT * FROM USUARIO;
SELECT * FROM PEDIDOS;