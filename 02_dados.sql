-- Sistema de Vendas
-- Script DML - Dados de exemplo
-- SGBD: PostgreSQL

-- Cadastro de marcas
INSERT INTO tb_marca (nome, descricao, ativo)
VALUES
    ('Samsung', 'Produtos eletrônicos', TRUE),
    ('Dell', 'Computadores e notebooks', TRUE),
    ('Apple', 'Produtos tecnológicos', TRUE);

-- Cadastro da categoria principal
INSERT INTO tb_categoria (nome, categoria_id)
VALUES ('Eletrônicos', NULL);

-- Cadastro de subcategorias
INSERT INTO tb_categoria (nome, categoria_id)
VALUES
    ('Informática',
     (SELECT id FROM tb_categoria
      WHERE nome = 'Eletrônicos')),

    ('Celulares',
     (SELECT id FROM tb_categoria
      WHERE nome = 'Eletrônicos'));

-- Cadastro de categoria de terceiro nível
INSERT INTO tb_categoria (nome, categoria_id)
VALUES
    ('Notebooks',
     (SELECT id FROM tb_categoria
      WHERE nome = 'Informática'));

-- Cadastro de produtos
INSERT INTO tb_produto (
    nome, descricao, preco, quantidadeestoque,
    marca_id, categoria_id, caminhoimagem
)
VALUES
    (
        'Galaxy S24',
        'Smartphone Samsung',
        3999.90,
        15,
        (SELECT id FROM tb_marca WHERE nome = 'Samsung'),
        (SELECT id FROM tb_categoria WHERE nome = 'Celulares'),
        NULL
    ),
    (
        'Dell Inspiron 15',
        'Notebook Dell',
        3499.90,
        10,
        (SELECT id FROM tb_marca WHERE nome = 'Dell'),
        (SELECT id FROM tb_categoria WHERE nome = 'Notebooks'),
        NULL
    ),
    (
        'iPhone 15',
        'Smartphone Apple',
        4599.90,
        8,
        (SELECT id FROM tb_marca WHERE nome = 'Apple'),
        (SELECT id FROM tb_categoria WHERE nome = 'Celulares'),
        NULL
    );