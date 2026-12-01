DROP TABLE IF EXISTS ITEM_PEDIDO;
DROP TABLE IF EXISTS PEDIDOS;
DROP TABLE IF EXISTS PRODUTO;
DROP TABLE IF EXISTS USUARIO;

CREATE TABLE USUARIO (
    EMAIL VARCHAR(50) PRIMARY KEY,
    SENHA VARCHAR(50) NOT NULL,

    CONSTRAINT CheckSenha
        CHECK (SENHA NOT LIKE '% %' AND SENHA <> ''),

    CONSTRAINT CheckEmail
        CHECK (EMAIL NOT LIKE '% %' AND EMAIL <> '')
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

    CONSTRAINT FK_EMAIL
        FOREIGN KEY (EMAIL) REFERENCES USUARIO(EMAIL)
);

CREATE TABLE ITEM_PEDIDO (
    IDITEM SERIAL PRIMARY KEY,
    IDPEDIDO INTEGER NOT NULL,
    IDPRODUTO INTEGER NOT NULL,
    QUANTIDADE INTEGER NOT NULL,
    PRECO_UNITARIO NUMERIC(10,2) NOT NULL,

    CONSTRAINT FK_PEDIDO
        FOREIGN KEY (IDPEDIDO)
        REFERENCES PEDIDOS(IDPEDIDO),

    CONSTRAINT FK_PRODUTO
        FOREIGN KEY (IDPRODUTO)
        REFERENCES PRODUTO(IDPRODUTO),

    CONSTRAINT CHECK_QUANTIDADE
        CHECK (QUANTIDADE > 0),

    CONSTRAINT CHECK_PRECO
        CHECK (PRECO_UNITARIO >= 0)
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

CREATE OR REPLACE FUNCTION cadastrar_usuario (
    Pemail VARCHAR(50),
    Psenha VARCHAR(50)
)
RETURNS VOID AS
$$
BEGIN

    INSERT INTO USUARIO (EMAIL, SENHA)
    VALUES (Pemail, Psenha);

END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION atualizar_preco_produto (
    Pnome VARCHAR(50),
    Pnovo_preco NUMERIC(10,2)
)
RETURNS INTEGER AS
$$
DECLARE
    total_alterados INTEGER;

BEGIN

    UPDATE PRODUTO
    SET PRECO = Pnovo_preco
    WHERE NOME = Pnome;

    GET DIAGNOSTICS total_alterados = ROW_COUNT;

    RAISE NOTICE
    'O total de % registro(s) referente(s) ao(s) parâmetro(s) % e % foi alterado(s) com sucesso!',
    total_alterados, Pnome, Pnovo_preco;

    RETURN total_alterados;

END;
$$ LANGUAGE plpgsql;

SELECT atualizar_preco_produto(
    'Pizza de calabresa',
    35.00
);

-- Consultar usuários
SELECT * FROM USUARIO;

-- Consultar produtos
SELECT * FROM PRODUTO;

-- Consultar pedidos
SELECT * FROM PEDIDOS;

-- Consultar itens dos pedidos
SELECT * FROM ITEM_PEDIDO;

SELECT
    P.IDPEDIDO,
    P.EMAIL,
    P.ENDERECO,
    P.TOTAL,
    PR.NOME AS PRODUTO,
    IP.QUANTIDADE,
    IP.PRECO_UNITARIO,
    (IP.QUANTIDADE * IP.PRECO_UNITARIO) AS SUBTOTAL

FROM PEDIDOS P

INNER JOIN ITEM_PEDIDO IP
    ON P.IDPEDIDO = IP.IDPEDIDO

INNER JOIN PRODUTO PR
    ON IP.IDPRODUTO = PR.IDPRODUTO

ORDER BY P.IDPEDIDO;