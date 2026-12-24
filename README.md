# SchoolTec - Sistema de Gestão Escolar

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-build-C71A36?logo=apachemaven)
![Status](https://img.shields.io/badge/status-%20concluido-yellow)
![License](https://img.shields.io/badge/license-MIT-blue)

Sistema de gestão escolar em **Java**, executado no console, para cadastro de alunos, professores, disciplinas, turmas e cursos, com matrículas e lançamento de notas. O projeto foi construído para praticar **Programação Orientada a Objetos**, **arquitetura em camadas** e **manipulação de arquivos**.

---

## Sumário

- [Funcionalidades](#funcionalidades)
- [Tecnologias](#tecnologias)
- [Arquitetura](#arquitetura)
- [Estrutura do projeto](#estrutura-do-projeto)
- [Como executar](#como-executar)
- [Persistência em CSV](#persistência-em-csv)
- [Regras de negócio](#regras-de-negócio)
- [Conceitos praticados](#conceitos-praticados)
- [Autor](#autor)
- [Licença](#licença)

---

## Funcionalidades

### Cadastros
- Alunos, professores, disciplinas, turmas e cursos
- Validação de campos obrigatórios e de duplicidade (CPF e matrícula/registro)

### Consultas
- Listagem de alunos, professores, disciplinas e turmas
- Busca por nome (ou parte do nome) de alunos e professores
- Busca por CPF, matrícula e registro

### Gerenciamento
- Edição de cadastro de aluno e professor
- Remoção de cadastro

### Ações acadêmicas
- Matrícula de aluno em turma, com bloqueio de matrícula duplicada
- Lançamento de notas (0 a 10) por aluno e disciplina
- Cálculo de média e situação (`EM_CURSO`, `APROVADO`, `REPROVADO`)

### Persistência
- Alunos e professores são salvos em arquivos **CSV** e carregados automaticamente ao iniciar o sistema

---

## Tecnologias

| Tecnologia | Uso |
|---|---|
| Java 17 | Linguagem |
| Maven | Gerenciamento de dependências e build |
| `java.nio.file` | Leitura e escrita de arquivos |
| Streams e `Optional` | Buscas e filtros |
| VS Code | Ambiente de desenvolvimento |

---

## Arquitetura

O sistema é dividido em camadas, para separar regras de negócio, acesso a dados e interface:

```
Main (menu / Scanner)
        |
     Service      -> regras de negócio e validações
        |
    Repository    -> interface genérica Repository<T, ID>
        |
  FileRepository  -> implementação em arquivo CSV
```

O **Service** depende apenas da interface `Repository<T, ID>`, e não de onde os dados ficam. Por isso é possível trocar o CSV por um banco de dados (JPA) sem alterar as regras de negócio.

```java
AlunoService alunoService =
        new AlunoService(new AlunoFileRepository("dados/alunos.csv"));
```

---

## Estrutura do projeto

```
sistema_escolar/
├── pom.xml
├── dados/                          # arquivos CSV (gerados/lidos em tempo de execução)
│   ├── alunos.csv
│   └── professores.csv
└── src/
    ├── main/java/com/sistemaescolar/
    │   ├── Main.java               # menu principal
    │   ├── model/                  # entidades do domínio
    │   │   ├── Pessoa.java         # classe base
    │   │   ├── Aluno.java
    │   │   ├── Professor.java
    │   │   ├── Disciplina.java
    │   │   ├── Turma.java
    │   │   ├── Curso.java
    │   │   ├── Matricula.java
    │   │   ├── Nota.java
    │   │   └── Situacao.java       # enum
    │   ├── service/                # regras de negócio
    │   │   ├── AlunoService.java
    │   │   ├── ProfessorService.java
    │   │   ├── MatriculaService.java
    │   │   └── NotaService.java
    │   ├── repository/
    │   │   ├── Repository.java     # interface genérica
    │   │   └── file/
    │   │       ├── AlunoFileRepository.java
    │   │       └── ProfessorFileRepository.java
    │   └── exception/              # exceções do domínio
    └── test/java/                  # testes
```

---

## Como executar

### Pré-requisitos

- [JDK 17](https://adoptium.net/) ou superior
- [Maven 3.8+](https://maven.apache.org/) (ou o Maven embutido da sua IDE)

### Passo a passo

```bash
# 1. Clonar o repositório
git clone https://github.com/SEU_USUARIO/sistema-escolar.git
cd sistema-escolar

# 2. Compilar
mvn clean compile

# 3. Executar
java -cp target/classes com.sistemaescolar.Main
```

> **Importante:** execute sempre a partir da pasta que contém o `pom.xml`. Os caminhos dos arquivos CSV (`dados/...`) são relativos à pasta de execução.

### Menu

```
============================
=        SCHOOLTEC         =
============================
  ------- Cadastro -------
= [1]  Cadastrar Aluno
= [2]  Cadastrar Professor
= [3]  Cadastrar Disciplina
= [4]  Cadastrar Turmas
= [5]  Cadastrar Curso
  -------- Listas --------
= [6]  Listar Alunos
= [7]  Listar Professores
= [8]  Listar Disciplinas
= [9]  Listar Turmas
  --------- Buscar --------
= [10] Buscar Aluno
= [11] Buscar Professor
  ------- Gerenciar -------
= [12] Editar cadastro
= [13] Remover cadastro
  --------- Acoes ---------
= [14] Matricular aluno
= [15] Lancar nota
= [0]  Sair
============================
```

---

## Persistência em CSV

Os dados de alunos e professores ficam na pasta `dados/`, com `;` como separador e **a primeira linha como cabeçalho**. O arquivo é lido uma vez, ao iniciar, e regravado a cada cadastro, edição ou remoção.

**`dados/alunos.csv`**

```csv
nome;cpf;dataNascimento;email;matricula;curso;notas
Ana Souza;11122233344;2003-05-14;ana@email.com;1001;ADS;8.5|7.0
Bruno Lima;55566677788;2002-11-02;bruno@email.com;1002;ENG;4.0|5.5
Matheus Oliveira;12345456570;2004-01-20;matheus@gmail.com;1003;ADM;
```

- As notas ficam em uma única coluna, separadas por `|`
- Alunos sem notas deixam a última coluna vazia
- Use ponto como separador decimal
- Salve os arquivos em **UTF-8**

> Os CPFs dos exemplos são fictícios.

---

## Regras de negócio

- **CPF** é único para alunos e professores
- **Matrícula** (aluno) e **registro** (professor) são únicos
- Notas devem estar entre **0 e 10**
- Um aluno não pode ser matriculado duas vezes na mesma turma
- Só é possível lançar nota em disciplina na qual o aluno esteja matriculado
- **Média** simples das notas; **aprovado** com média igual ou superior a 6,0

---

## Conceitos praticados

- **POO:** herança (`Pessoa` -> `Aluno` e `Professor`), encapsulamento, composição e enums
- **Interfaces e generics:** `Repository<T, ID>`
- **Arquitetura em camadas:** model, service, repository e exception
- **Tratamento de exceções:** exceções próprias, como `CadastroDuplicadoException` e `NotaInvalidaException`
- **Coleções, Streams e `Optional`** para buscas
- **Manipulação de arquivos** com `Files`, `try-with-resources` e `UncheckedIOException`
- **Maven** para build e organização do projeto

---

## Autor

**FERNANDO**

- GitHub: [@fernando](https://github.com/Fer123412)
- LinkedIn: [Fernando Matias](www.linkedin.com/in/fernando-matias)

---

## Licença

Distribuído sob a licença MIT. Consulte o arquivo `LICENSE` para mais informações.
