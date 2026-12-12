# Radar de Concursos

Aplicação web de aprendizagem para praticar fundamentos de desenvolvimento e QA usando um domínio simples: cadastro de concursos públicos.

O projeto foi pensado para evoluir junto com os estudos. Ele começa pequeno, com uma interface web, regras de negócio fáceis de entender e testes automatizados que servem de exemplos.

Repositório no GitHub: https://github.com/gildoneto/radar-concursos

> **Atenção:** os concursos e as datas pré-cadastrados são fictícios. Eles não representam editais ou calendários oficiais.

## O que já é possível fazer

- Listar concursos ordenados pela data da prova.
- Cadastrar um concurso.
- Editar um concurso cadastrado.
- Excluir um concurso.
- Consultar os dados de exemplo carregados ao iniciar a aplicação.
- Receber mensagens de validação para campos obrigatórios e datas inconsistentes.

Cada registro contém nome do concurso, órgão, cargo, localidade, início e fim das inscrições, data da prova e um link opcional para o edital.

### Regra de negócio inicial

As datas precisam estar nesta ordem:

1. Início das inscrições.
2. Fim das inscrições, depois do início.
3. Data da prova, depois do fim das inscrições.

Essa regra simples já permite escrever cenários válidos e inválidos, testar limites e discutir critérios de aceite.

## Tecnologias

- Java 21
- Spring Boot
- Maven Wrapper
- Spring MVC e Thymeleaf
- Spring Data JPA
- Banco H2 em memória
- JUnit 5 e MockMvc

O Thymeleaf mantém a interface e o servidor no mesmo projeto Java, reduzindo a quantidade de ferramentas necessárias para começar. O H2 em memória não exige instalar ou configurar um banco de dados.

## Requisitos para executar

1. **Java 21 ou superior.** O projeto foi configurado para compilar com Java 21. Uma versão LTS recente é recomendada.
2. **Acesso à internet na primeira execução.** O Maven Wrapper baixa uma distribuição Maven e as dependências do projeto. Depois disso, o Maven pode reutilizar os arquivos locais.
3. Um terminal: Terminal no macOS/Linux ou PowerShell no Windows.

Não é necessário instalar Maven separadamente: os comandos abaixo usam o Maven Wrapper incluído no repositório (`mvnw`/`mvnw.cmd`).

### Conferir o Java

No terminal, execute:

```text
java -version
```

Confirme que a versão principal é 21 ou superior. Se o comando não existir ou mostrar uma versão anterior, instale um JDK 21 antes de continuar. Um JDK inclui as ferramentas necessárias para executar e testar o projeto.

## Baixar e abrir o projeto

Clone o repositório com a URL pública do projeto:

```bash
git clone https://github.com/gildoneto/radar-concursos.git
cd radar-concursos
```

No GitHub Desktop, também é possível escolher **File → Clone repository**, selecionar o repositório e abrir a pasta clonada no VS Code.

### Publicar a primeira versão no GitHub

Este projeto já contém um repositório Git local. Para publicar a primeira versão:

1. Crie no GitHub um repositório vazio chamado `radar-concursos`. Não marque as opções para gerar README, `.gitignore` ou licença, porque esses arquivos já existem aqui.
2. Na pasta do projeto, associe o repositório remoto e envie os arquivos:

```bash
git remote add origin https://github.com/gildoneto/radar-concursos.git
git add .
git commit -m "feat: cria aplicação inicial de concursos"
git push -u origin main
```

Se preferir, o GitHub Desktop também pode publicar o repositório local usando **Publish repository**.

## Executar a aplicação

Escolha o comando do seu sistema operacional, a partir da pasta `radar-concursos`.

### macOS ou Linux

```bash
./mvnw spring-boot:run
```

Se o terminal informar que `mvnw` não pode ser executado, dê permissão ao script uma vez e tente novamente:

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

### Windows (PowerShell)

```powershell
.\mvnw.cmd spring-boot:run
```

Quando o log indicar que a aplicação iniciou, abra no navegador:

```text
http://localhost:8080
```

Para encerrar, volte ao terminal e pressione `Ctrl+C`.

## Executar os testes

Os testes também baixam dependências Maven na primeira execução.

### macOS ou Linux

```bash
./mvnw test
```

### Windows (PowerShell)

```powershell
.\mvnw.cmd test
```

O comando termina com `BUILD SUCCESS` quando os testes passam. Se algum teste falhar, o Maven mostra o nome do teste e a causa no terminal. Os relatórios detalhados ficam em `target/surefire-reports/`.

## Dados e banco de dados

O projeto usa o H2 em memória. Ao iniciar a aplicação, os dois concursos fictícios são inseridos se o banco estiver vazio. Os registros que você criar, editar ou excluir existem somente enquanto a aplicação está rodando: ao encerrá-la, o banco é descartado e os dados iniciais são carregados novamente na próxima execução.

O console do H2 para exploração local está disponível em:

```text
http://localhost:8080/h2-console
```

Use estes dados de conexão:

| Campo | Valor |
|---|---|
| JDBC URL | `jdbc:h2:mem:radarconcursos` |
| User Name | `sa` |
| Password | deixe vazio |

O console é apenas um recurso de aprendizagem local, não uma configuração para publicar em produção.

## Materiais das aulas

Os documentos gerados pelas aulas ficam em [`docs/aulas/`](docs/aulas/) e servem de apoio aos estudos e de contexto para contribuições ao projeto:

- [Resumo da Aula 2 — Fundamentos + BDD](docs/aulas/Resumo%20Aula%202%20-%20Fundamentos%20%2B%20BDD.pdf): fundamentos de testes e BDD.
- [Guia da Academia QE — Allan Lauzid](https://allanlauzid.github.io/guia-academia-qe/#home): material complementar para apoiar os estudos dos alunos. O guia oferece contexto educacional, mas não altera as regras atuais da aplicação.

### Atividades práticas

- [Atividade 1 — Compras online de roupas](docs/atividades/atividade-1-compras-online.feature): histórias de usuário, site de prática e instruções de entrega.

## Exemplos de cenários BDD

Os cenários abaixo são exemplos para discutir comportamento e critérios de aceite antes de automatizá-los:

```gherkin
Funcionalidade: Cadastro de concursos

  Cenário: cadastrar um concurso com datas válidas
    Dado que estou no formulário de novo concurso
    Quando preencho os campos obrigatórios
    E informo o fim das inscrições depois do início
    E informo a prova depois do fim das inscrições
    E salvo o concurso
    Então o concurso aparece na lista

  Cenário: impedir que a prova aconteça durante as inscrições
    Dado que estou preenchendo um concurso
    Quando informo uma data de prova anterior ao fim das inscrições
    E tento salvar o concurso
    Então vejo uma mensagem explicando a ordem esperada das datas
    E o concurso não é cadastrado
```

## Estrutura do projeto

```text
src/
├── main/
│   ├── java/br/com/davi/radarconcursos/
│   │   ├── config/       # Dados fictícios carregados no início
│   │   ├── controller/   # Rotas web e preparação das páginas
│   │   ├── model/        # Entidade e validações de concurso
│   │   ├── repository/   # Acesso aos dados com Spring Data JPA
│   │   └── service/      # Operações e busca de concursos
│   └── resources/
│       ├── static/css/   # Estilos da interface
│       ├── templates/    # Páginas Thymeleaf
│       └── application.properties
└── test/
    └── java/             # Testes unitários e de integração
```

## Como explorar o código

Uma sequência sugerida para quem está começando:

1. Execute a aplicação e percorra manualmente os fluxos de listar, cadastrar, editar e excluir.
2. Abra `ConcursoTest` e observe os testes unitários da regra das datas.
3. Abra `ConcursoControllerTest` e veja como MockMvc envia requisições HTTP sem abrir um navegador.
4. Mude um critério ou regra, escreva primeiro um cenário que descreva o comportamento esperado e então implemente a alteração.
5. Tente explorar casos-limite: campos vazios, datas iguais, fim antes do início, prova no mesmo dia do fim das inscrições e edição de um concurso inexistente.

## Problemas comuns

### `java: command not found` ou `java não é reconhecido`

O JDK não está instalado ou não está configurado no `PATH`. Instale um JDK 21 ou superior, abra um terminal novo e confira novamente com `java -version`.

### `Permission denied` ao executar `./mvnw`

No macOS/Linux, execute `chmod +x mvnw` na pasta do projeto e tente novamente.

### A porta 8080 já está em uso

Encerre a outra aplicação que usa a porta 8080 ou inicie esta aplicação em outra porta:

```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

No Windows PowerShell, use:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--server.port=8081"
```

Depois abra `http://localhost:8081`.

### O Maven Wrapper não consegue baixar arquivos

Confira a conexão com a internet e tente novamente. Em redes corporativas ou escolares, um proxy ou firewall pode bloquear o download do Maven ou das dependências.

## Próximas ideias (fora do MVP)

- Busca e filtros por órgão, localidade ou período.
- Status de inscrição calculado a partir das datas.
- Cenários de aceitação automatizados com Cucumber.
- Testes de interface no navegador.
- Persistência em banco de dados que mantenha os dados entre reinicializações.

Esses itens ficam para depois para que a primeira versão seja fácil de executar, entender e testar.
