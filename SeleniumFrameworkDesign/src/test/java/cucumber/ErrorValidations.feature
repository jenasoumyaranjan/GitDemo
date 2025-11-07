@tag
Feature:Error validation
I want to use this templete for my future file


@ErrorValidation
Scenario Outline:Title of your scenario outline
 Given I landed on Ecommerce page
 When Logged in with username <name> and password <password>
 Then "Incorrect email or password." message is displayed
 
 Examples:
      | name                          | password      |
      | jenasoumyaranjan316@gmail.com | Liku@13       |

