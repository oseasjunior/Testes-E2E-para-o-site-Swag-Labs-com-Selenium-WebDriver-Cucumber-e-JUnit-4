            # language: pt
            Funcionalidade: Login no sistema Swag

            Esquema do Cenário: Login com diferentes usuários
            Dado que estou na página de login
            Quando eu insiro usuário "<usuario>" e senha "<senha>"
            E clico no botão de login
            Então devo ver "<resultado>"

            Exemplos:
            | usuario                 | senha        | resultado                                           |
            | standard_user           | secret_sauce | página inicial com produtos                         |
            | locked_out_user         | secret_sauce | Epic sadface: Sorry, this user has been locked out. |
            | problem_user            | secret_sauce | acesso com comportamentos inesperados               |
            | performance_glitch_user | secret_sauce | acesso com lentidão perceptível                     |
            | error_user              | secret_sauce | acesso com falhas de renderização                   |
            | visual_user             | secret_sauce | acesso com problemas visuais                        |
