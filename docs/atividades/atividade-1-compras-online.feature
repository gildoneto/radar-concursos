Funcionalidade: Lista de tarefas
  Exemplo independente da atividade de compras, para demonstrar a estrutura Gherkin.

  Cenário: adicionar uma tarefa à lista
    Dado que estou na lista de tarefas
    Quando adiciono a tarefa "Estudar Gherkin"
    Então vejo "Estudar Gherkin" na lista

Funcionalidade: Atendimento ao Cliente (Contact Us)

  Cenário: Enviar mensagem de atendimento com sucesso
    Dado que o usuário acessa a página "Contact Us"
    Quando preenche os campos "Name", "Email", "Subject" e "Message" com dados válidos
    E anexa um arquivo válido
    E clicar no botão "Submit"
    E confirma o alerta do navegador
    Então o sistema deve exibir a mensagem "Success! Your details have been submitted successfully."

