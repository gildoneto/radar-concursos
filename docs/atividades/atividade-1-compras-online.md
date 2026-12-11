Funcionalidade: Lista de tarefas
  Exemplo independente da atividade de compras, para demonstrar a estrutura Gherkin.

  Cenário: adicionar uma tarefa à lista
    Dado que estou na lista de tarefas
    Quando adiciono a tarefa "Estudar Gherkin"
    Então vejo "Estudar Gherkin" na lista



                    
------------------------------------------------------------------------------

                            ATIVIDADE

Gherkin

Funcionalidade: Cadastro do usuario ()

    Cenário: Usuario quer cadastrar no site para efetuar compras:

        Dado  que o usuarios acessa a página de login/singup "/login"
        quando preenche os campos com dados válidos
        E  Clica em "singup"
        E  È redirecionado para pagina de Account information "/Singup"
        E  preenche os campos de cadastro de forma correta
        E  Clica em "Create Account" 
        Então  visualiza a mensagem "ACCOUNT CREATED!"


--------------------------------------------------------------------------


Funcionalidade: Atendimento ao Cliente (Contact Us)

    Cenário: Enviar mensagem de atendimento com sucesso
        
        Dado que o usuário acessa a página "Contact Us"
        Quando preenche os campos "Name", "Email", "Subject" e "Message" com dados válidos
        E anexa um arquivo válido ( Não obrigatorio)
        E clicar no botão "Submit"
        E confirma o alerta do navegador
        Então o sistema deve exibir a mensagem "Success! Your details have been submitted successfully."


--------------------------------------------------------------------------------


Funcionalidade: Login

    Cenário: Usuario quer fazer o login no site para efetuar compras:

        Dado  que o usuarios acessa a página de login/singup "/login"
        Quando preenche os campos com dados válidos
        E  Clica em "Login"
        Então  È redirecionado para pagina inicial do site ja "Logado"


--------------------------------------------------------------------------------










---------------------------------------------------------------------------------

Funcionalidade: Checkout de vendas

    Cenário: Usuario quer Efetuar a compra:

        Dado  que o usuarios acessa a página de carrinho de compras com itens /view_cart
        Quando Clica em "Proceed To Checkout"
        E é redirecionado para página de review do pedido "Review Your Order"
        E  Clica em "Place Order"
        E é redirecionado para página de pagamento "Payment"
        E  Preenche os dados de pagamento válidos
        E  Clica em "Pay and Confirm Order"
        Então  Visualiza a mensagem de confirmação do pedido "Order Placed"
