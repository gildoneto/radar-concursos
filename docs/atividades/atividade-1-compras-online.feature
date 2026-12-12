Funcionalidade: Lista de tarefas
Exemplo independente da atividade de compras, para demonstrar a estrutura Gherkin.

  Cenário: adicionar uma tarefa à lista
    Dado que estou na lista de tarefas
    Quando adiciono a tarefa "Estudar Gherkin"
    Então vejo "Estudar Gherkin" na lista
    

                    
------------------------------------------------------------------------------

                            ATIVIDADE
# language: pt

    Gherkin

Funcionalidade: Cadastro do usuário
  Cenário: Usuário quer cadastrar no site para efetuar compras
    Dado que o usuário acessa a página de login/signup "/login"
    Quando preenche os campos com dados válidos
    E clica em "Signup"
    E é redirecionado para a página de Account Information "/signup"
    E preenche os campos de cadastro de forma correta
    E clica em "Create Account"
    Então visualiza a mensagem "ACCOUNT CREATED!"

  --------------------------------------------------------------------------------

Funcionalidade: Atendimento ao Cliente (Contact Us)
  Cenário: Enviar mensagem de atendimento com sucesso
    Dado que o usuário acessa a página "Contact Us"
    Quando preenche os campos "Name", "Email", "Subject" e "Message" com dados válidos
    E anexa um arquivo válido (não obrigatório)
    E clica no botão "Submit"
    E confirma o alerta do navegador
    Então o sistema deve exibir a mensagem "Success! Your details have been submitted successfully."

  --------------------------------------------------------------------------------

Funcionalidade: Login
  Cenário: Usuário quer fazer o login no site para efetuar compras
    Dado  que o usuário acessa a página de login/signup "/login"
    Quando  preenche os campos com dados válidos
    E  clica em "Login"
    Então  é redirecionado para a página inicial do site já "Logado"

  --------------------------------------------------------------------------------

Funcionalidade: Adicionar compras ao carrinho
  Cenário: Usuário quer adicionar itens ao carrinho
    Dado  que o usuário já está logado
    E  está visualizando os itens para compra
    Quando  clica em "Add to cart"
    Então  visualiza a notificação "Added!"

  --------------------------------------------------------------------------------

Funcionalidade: Remover itens do carrinho
  Cenário: Usuário quer apagar um item do carrinho de compras
    Dado  que o usuário está visualizando a página do carrinho "/view_cart"
    Quando  clica no "X" no item adicionado
    Então  apaga o item do carrinho de forma instantânea

  --------------------------------------------------------------------------------

Funcionalidade: Checkout de vendas

  Cenário: Revisar pedido antes do pagamento
    Dado que o usuário possui itens no carrinho "/view_cart"
    Quando clica em "Proceed To Checkout"
    Então é redirecionado para a página de revisão "Review Your Order"

  Cenário: Finalizar pagamento do pedido com sucesso
    Dado que o usuário está na página de pagamento "/payment" com um pedido ativo
    Quando preenche os dados de pagamento válidos
    E clica em "Pay and Confirm Order"
    Então visualiza a mensagem de confirmação "Order Placed"