
# Sistema de Vendas — Gerenciamento de Catálogo

## Identificação

- **Responsável pela nova versão:** Priscila Ketley da Fonseca Santos
- **Autoria do projeto original:** Jackeline Daiane Neres de Jesus
- **Projeto de origem:** https://github.com/jackelineneres/sistema-vendas
- **Disciplina:** Programação Web II
- **Professor:** Danilo Souza Almeida
- **Instituição:** IFTM
- **Modalidade desta cópia:** Base autorizada para estudo e adaptação individual

## Sobre o projeto

O projeto consiste no desenvolvimento de um sistema web para gerenciamento de catálogo de vendas, permitindo o cadastro, consulta, edição e exclusão de marcas, categorias e produtos.

A aplicação utiliza arquitetura em camadas, persistência de dados em banco relacional e interfaces desenvolvidas com JSF e PrimeFaces.

## Tecnologias utilizadas

- Java 21
- Jakarta EE
- Jakarta Faces (JSF)
- PrimeFaces 15
- Hibernate / JPA
- PostgreSQL
- Maven
- WildFly 41
- IntelliJ IDEA
- Git e GitHub

## Funcionalidades

### Marcas

- Cadastro, edição, listagem e exclusão.
- Validação de nomes duplicados.
- Controle de marcas ativas e inativas.
- Bloqueio de exclusão de marcas vinculadas a produtos.

### Categorias

- Cadastro, edição, listagem e exclusão.
- Relacionamento hierárquico entre categorias.
- Cadastro de subcategorias em múltiplos níveis.
- Prevenção de relacionamentos circulares.
- Bloqueio de exclusão de categorias com vínculos.

### Produtos

- Cadastro, edição, listagem e exclusão.
- Associação com marcas e categorias.
- Controle de preço e quantidade em estoque.
- Upload de imagens JPG, PNG e WEBP.
- Limite de 5 MB por imagem.
- Validação da assinatura binária dos arquivos.
- Pré-visualização e exibição de miniaturas.

### Interface

- Menu de navegação entre os módulos.
- Paginação, ordenação e filtros de pesquisa.
- Mensagens de sucesso e erro.
- Diálogos de confirmação de exclusão.
- Estilização personalizada com CSS.

## Arquitetura do projeto

O sistema foi organizado em camadas:

- `model`: entidades e mapeamentos JPA.
- `dao`: acesso e persistência de dados.
- `service`: regras de negócio e validações.
- `controller`: comunicação entre interface e serviços.
- `util`: armazenamento e validação de imagens.
- `servlet`: disponibilização das imagens armazenadas.

## Banco de dados

O sistema utiliza PostgreSQL com as seguintes tabelas:

- `tb_marca`
- `tb_categoria`
- `tb_produto`

Os scripts SQL estão disponíveis na pasta `sql`:

- `01_estrutura.sql`: criação das tabelas.
- `02_dados.sql`: inserção de dados de exemplo.

## Instruções de execução

### 1. Pré-requisitos

- Java 21
- Maven
- PostgreSQL
- WildFly 41
- Driver JDBC do PostgreSQL

### 2. Configuração do banco de dados

Crie um banco de dados chamado:

```sql
CREATE DATABASE sistema_vendas;
```

Execute os scripts da pasta `sql` no banco recém-criado, caso deseje utilizar os dados de exemplo.

### 3. Configuração do WildFly

Configure o driver JDBC do PostgreSQL e um DataSource com as seguintes informações:

- JNDI: `java:/PostgresDS`
- URL: `jdbc:postgresql://localhost:5432/sistema_vendas`
- Usuário: postgres
- Senha: senha configurada no PostgreSQL local.

A unidade de persistência utilizada é `VendasPU`.

### 4. Compilação

Execute na pasta principal do projeto:

```bash
cd ppw2-java-web-maven
mvn clean package
```

### 5. Implantação

Copie o arquivo WAR gerado na pasta `target` para o diretório `standalone/deployments` do WildFly.

Inicie o servidor utilizando o arquivo `standalone.bat` no Windows.

### 6. Acesso ao sistema

Acesse:

http://localhost:8080/ppw2-java-web-maven-1.0/inicio.xhtml

### 7. Armazenamento de imagens

As imagens são armazenadas no diretório:

`~/sistema-vendas/imagens`

A pasta é criada automaticamente durante o upload.

## Capturas de tela

### Página inicial

![Página inicial](screenshots/inicio.png)

### Cadastro de marcas

![Marcas](screenshots/marcas.png)

### Cadastro de categorias

![Categorias](screenshots/categorias.png)

### Cadastro de produtos

![Produtos](screenshots/produtos.png)

## Considerações finais

O desenvolvimento deste projeto permitiu aplicar conceitos de programação web corporativa, arquitetura em camadas, persistência de dados, relacionamentos entre entidades, validações de negócio e construção de interfaces utilizando JSF e PrimeFaces.

Projeto desenvolvido para fins acadêmicos.
