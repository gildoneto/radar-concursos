# Contexto para agentes de IA

Leia este arquivo e o `README.md` antes de propor ou implementar mudanças. O README é a referência para instruções de instalação, execução e uso; este arquivo preserva a intenção do projeto e orienta futuras contribuições.

## Propósito

O **Radar de Concursos** é um projeto educacional para Davi, que está começando a estudar QA. O objetivo é transformar conceitos teóricos em prática: explorar uma aplicação real, escrever critérios de aceite, pensar em cenários BDD e exercitar testes unitários, de integração, regressão e exploração.

O mantenedor tem experiência em frontend e está iniciando este projeto em Java. Mantenha o código legível para quem está aprendendo: prefira soluções diretas, nomes claros e explicações em português do Brasil. Não acrescente complexidade apenas para antecipar funcionalidades futuras.

## Materiais das aulas

Os documentos em `docs/aulas/` fornecem contexto educacional para atividades relacionadas às aulas. Consulte os materiais pertinentes antes de propor cenários ou explicações sobre esses assuntos; para ler o conteúdo de um PDF, use um leitor de PDF ou extraia o texto, por exemplo, com `pdftotext`. Os materiais são referências de estudo e não alteram, por si só, as regras atuais da aplicação.

## Produto e regras atuais

A aplicação permite listar, cadastrar, editar e excluir concursos. Cada concurso possui:

- nome e órgão;
- cargo e localidade;
- início e fim das inscrições;
- data da prova;
- link opcional para o edital.

Campos textuais principais e datas são obrigatórios. As datas devem respeitar a ordem: início das inscrições, fim das inscrições e data da prova. O fim deve ser posterior ao início e a prova deve ocorrer depois do fim das inscrições.

Os registros carregados na inicialização são fictícios. Nunca os apresente como editais, órgãos ou datas oficiais. A aplicação não tem autenticação, autorização nem persistência durável; os dados ficam no H2 em memória e são descartados quando o processo termina.

## Tecnologias e organização

- Java 21 como versão-alvo, Spring Boot 4.2.0 e Maven Wrapper.
- Spring MVC e Thymeleaf: interface renderizada no servidor; não há frontend SPA separado.
- Spring Data JPA e H2 em memória.
- JUnit 5 e MockMvc para testes.

O código Java fica em `src/main/java/br/com/davi/radarconcursos/`:

- `model/Concurso.java`: entidade, campos e validações.
- `repository/ConcursoRepository.java`: consultas JPA.
- `service/ConcursoService.java`: operações e busca de concursos.
- `controller/ConcursoController.java`: rotas HTTP e páginas.
- `config/DadosIniciais.java`: exemplos fictícios carregados quando o banco está vazio.

As páginas ficam em `src/main/resources/templates/concursos/`; os estilos, em `src/main/resources/static/css/`. Os testes seguem a mesma organização de pacotes em `src/test/java/`.

## Rotas existentes

- `GET /`: lista concursos.
- `GET /concursos/novo`: formulário de cadastro.
- `POST /concursos`: cria um concurso.
- `GET /concursos/{id}/editar`: formulário de edição.
- `POST /concursos/{id}/editar`: atualiza um concurso.
- `POST /concursos/{id}/excluir`: exclui um concurso.

## Diretrizes para mudanças

1. Entenda a regra e o comportamento atual antes de editar. Preserve os fluxos existentes, exceto quando a solicitação pedir explicitamente uma mudança.
2. Para comportamento novo, defina exemplos de aceite em linguagem clara (BDD/Gherkin é apropriado) e adicione testes focados que cubram o comportamento e seus limites.
3. Use testes unitários para regras isoladas e MockMvc/testes de integração para fluxos web e persistência. Execute `./mvnw test` antes de concluir.
4. Mantenha interface, mensagens e documentação voltadas ao usuário em português do Brasil.
5. Se mudar como instalar, executar, testar, persistir ou usar a aplicação, atualize o `README.md`.
6. Mantenha os dados demonstrativos explicitamente fictícios. Não faça requisições a serviços externos nem dependa de editais reais para o fluxo principal.
7. Não adicione autenticação, banco persistente, Cucumber, automação de navegador ou outro escopo futuro sem solicitação. São possibilidades de evolução, não requisitos atuais.
8. Não faça commit, push nem configure um remoto sem solicitação explícita.

## Comandos principais

Na raiz do repositório:

```bash
./mvnw test
./mvnw spring-boot:run
```

No Windows PowerShell, use `.\mvnw.cmd test` e `.\mvnw.cmd spring-boot:run`. A aplicação fica em `http://localhost:8080`. O README contém requisitos, configuração do H2 e solução de problemas.
