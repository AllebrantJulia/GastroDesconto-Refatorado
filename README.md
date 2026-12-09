
# GastroDesconto - Refatorado

## Sobre o projeto

O GastroDesconto é um sistema desenvolvido para facilitar o acesso a restaurantes, cupons de desconto e avaliações de estabelecimentos gastronômicos.

Este repositório corresponde à Etapa 6 e 7 do Projeto Integrador do curso Técnico em Desenvolvimento de Sistemas do Senac.

O projeto foi desenvolvido a partir da refatoração do sistema desktop das etapas anteriores, com foco na qualidade do código, na organização das responsabilidades e na aplicação dos princípios SOLID.

## Objetivos da refatoração

- Separar as regras de negócio da interface gráfica Java Swing.
- Reduzir o acoplamento entre as classes.
- Melhorar a organização e a manutenção do código.
- Identificar e eliminar code smells.
- Aplicar os princípios SOLID.
- Melhorar o tratamento de exceções.
- Proteger as senhas dos usuários.
- Facilitar a realização de testes.
- Preparar o sistema para uma futura implementação web.

## Tecnologias utilizadas

- Java 25
- Apache NetBeans
- Apache Maven
- MySQL
- MySQL Workbench
- JDBC
- MySQL Connector/J 9.5.0
- BCrypt (jBCrypt 0.4)
- Git
- GitHub

## Arquitetura do projeto

O sistema foi organizado em camadas, permitindo a separação das responsabilidades e a reutilização das regras de negócio independentemente da interface gráfica.

| Pacote | Responsabilidade |
| --- | --- |
| app | Classe principal e execução dos testes |
| conexao | Gerenciamento da conexão com o banco de dados |
| dao | Implementação das operações de persistência |
| exception | Tratamento personalizado de exceções |
| model | Representação das entidades do sistema |
| repository | Interfaces e contratos de persistência |
| service | Regras de negócio e validações |
| util | Métodos utilitários reutilizáveis |

## Princípios SOLID

### S - Single Responsibility Principle (SRP)

As responsabilidades foram distribuídas entre classes específicas.

As classes Service concentram as regras de negócio, enquanto as classes DAO são responsáveis pelo acesso ao banco de dados.

As classes Validador e SenhaUtil centralizam responsabilidades relacionadas à validação de campos e à proteção de senhas.

### O - Open/Closed Principle (OCP)

A utilização de interfaces Repository facilita a criação de novas implementações de persistência sem exigir alterações nas classes de serviço que utilizam esses contratos.

### L - Liskov Substitution Principle (LSP)

As classes DAO implementam os contratos definidos pelas interfaces Repository, permitindo sua utilização pelas classes de serviço por meio dessas abstrações.

### I - Interface Segregation Principle (ISP)

Foram utilizadas interfaces específicas para cada entidade, evitando a criação de uma única interface genérica com operações desnecessárias.

### D - Dependency Inversion Principle (DIP)

As classes de serviço dependem das interfaces Repository, em vez de depender diretamente das implementações DAO.

As dependências são recebidas por meio dos construtores.

## Principais refatorações

- Separação das regras de negócio da interface gráfica.
- Criação das classes de serviço.
- Criação das interfaces de persistência.
- Utilização de injeção de dependências pelo construtor.
- Remoção da dependência de componentes Swing na camada de persistência.
- Centralização das validações repetidas na classe Validador.
- Utilização de listas de objetos para retornar os dados consultados.
- Criação da exceção personalizada PersistenciaException.
- Utilização de try-with-resources para fechamento dos recursos JDBC.
- Utilização de PreparedStatement nas operações com parâmetros.
- Centralização da proteção de senhas na classe SenhaUtil.

## Padrões e técnicas de desenvolvimento

- DAO (Data Access Object).
- Repository.
- Injeção de dependências.
- Arquitetura em camadas.
- Extração de métodos e classes.
- Encapsulamento.
- Reutilização de código.

## Funcionalidades

- Cadastro de restaurantes.
- Consulta de restaurantes.
- Cadastro de usuários.
- Cadastro de avaliações.
- Cadastro de cupons de desconto.
- Consulta de cupons.
- Filtragem de cupons disponíveis.

## Regras de negócio

- Validação dos campos obrigatórios.
- Validação do tamanho máximo dos campos.
- Validação do formato de e-mail.
- Verificação de e-mails duplicados.
- Avaliações com notas entre 1 e 5.
- Verificação da existência do restaurante informado.
- Validação do formato e da validade das datas dos cupons.
- Impedimento do cadastro de cupons vencidos.
- Descontos entre 1% e 100%.
- Filtragem de cupons dentro do prazo de validade.

## Segurança

Foram implementadas melhorias relacionadas à proteção dos dados e ao acesso ao banco de dados:

- Geração de hash das senhas dos novos usuários utilizando BCrypt.
- Verificação de senhas por meio do hash.
- Utilização de PreparedStatement para reduzir riscos de SQL Injection.
- Configuração das credenciais do MySQL por variáveis de ambiente.
- Exclusão de arquivos locais de configuração e compilação por meio do .gitignore.

As credenciais pessoais do banco de dados não devem ser publicadas no repositório.

## Banco de dados

O sistema utiliza o banco de dados MySQL denominado gastrodesconto, contendo as seguintes tabelas:

- restaurante
- usuario
- avaliacao
- cupom

A estrutura do banco de dados das etapas anteriores foi mantida para permitir a continuidade do projeto.

## Testes realizados

Os testes foram implementados e executados no método main da classe GastroDescontoRefatorado.

| Teste | Descrição | Resultado |
| --- | --- | --- |
| 01 | Conexão com o MySQL | Aprovado |
| 02 | Cadastro de restaurante | Aprovado |
| 03 | Cadastro de usuário e proteção da senha | Aprovado |
| 04 | Cadastro de avaliação | Aprovado |
| 05 | Cadastro de cupom | Aprovado |
| 06 | Listagem e filtragem de cupons | Aprovado |
| 07 | Validação das regras de negócio | Aprovado |

Também foram verificadas as informações cadastradas diretamente no MySQL Workbench.

Os testes demonstraram o funcionamento das operações e das regras de negócio sem a necessidade de utilização da interface gráfica.

## Como executar

1. Clone ou baixe este repositório.
2. Abra o projeto Maven no Apache NetBeans.
3. Utilize o JDK 25.
4. Inicie o servidor MySQL.
5. Importe o script SQL do banco de dados GastroDesconto desenvolvido nas etapas anteriores.
6. Configure as variáveis de ambiente DB_USUARIO e DB_SENHA conforme as credenciais do seu MySQL.
7. Reinicie o NetBeans após configurar as variáveis de ambiente.
8. Execute Clean and Build.
9. Execute a classe GastroDescontoRefatorado.
10. Confira os resultados dos testes na janela de saída do NetBeans.

Observação: os testes de cadastro inserem registros fictícios no banco de dados. Recomenda-se utilizar um banco destinado aos testes.

## Status do projeto

Refatoração da Etapa 6 e implementação dos testes unitários da Etapa 7 concluídas, com 100% de aprovação dos 13 testes JUnit.

## Projeto original

https://github.com/AllebrantJulia/GastroDesconto

## Projeto Integrador - Etapa 7

### Testes unitários com JUnit

Nesta etapa, foram implementados testes unitários para
verificar as regras de negócio do sistema GastroDesconto,
aproveitando a arquitetura desenvolvida na Etapa 6.

### Tecnologias utilizadas

- Java 25
- Apache NetBeans
- Apache Maven
- JUnit Jupiter 5.13.4
- Maven Surefire 3.5.4

### Estrutura dos testes

Os testes foram organizados no diretório `src/test/java`,
separadamente do código-fonte principal.

| Classe de teste | Quantidade de testes |
|---|---:|
| ValidadorTest | 6 |
| CupomServiceTest | 7 |
| Total | 13 |

### Cenários testados

#### ValidadorTest

- Campo preenchido corretamente.
- Campo vazio.
- Campo nulo.
- Campo contendo apenas espaços.
- Campo acima do tamanho permitido.
- Campo com tamanho máximo permitido.

#### CupomServiceTest

- Cupom com validade futura.
- Cupom com validade no dia atual.
- Cupom vencido.
- Cupom com data inexistente.
- Cupom com formato de data incorreto.
- Cupom com validade nula.
- Cupom nulo.

### Execução dos testes

No Apache NetBeans, clique com o botão direito sobre
o projeto e selecione a opção **Test**.

Também é possível executar os testes pelo terminal,
na pasta do projeto, utilizando o comando:

```bash
mvn test
```

Os testes unitários não necessitam de conexão com
o banco de dados MySQL.

### Resultados obtidos

- Testes executados: 13
- Testes aprovados: 13
- Falhas: 0
- Erros: 0
- Testes ignorados: 0
- Taxa de aprovação: 100%
- Resultado da compilação: BUILD SUCCESS

### Conclusão da Etapa 7

A implementação dos testes unitários permitiu verificar
o comportamento das regras de negócio relacionadas à
validação de campos e à validade dos cupons.

A separação de responsabilidades realizada na Etapa 6
facilitou a implementação dos testes, sem a necessidade
de acesso ao banco de dados ou à interface gráfica.

## Autoria

**Ana Júlia Allebrant**

- Instituição: Senac
- Curso: Técnico em Desenvolvimento de Sistemas
- Atividade: Projeto Integrador - Etapa 7
- Ano: 2026

Projeto desenvolvido para fins acadêmicos.
