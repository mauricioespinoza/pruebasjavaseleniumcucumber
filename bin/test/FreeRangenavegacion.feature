Feature: Barra headmenu (navegacion) me permite navegar a todas las subsecciones
        Para ver las paginas de FreeRangerTest
        sin login
        Click en los link

    Background: I am on the Free Range Testers web without logging in.
        Given I navigate to www.freerangetesters.com
    
    Scenario Outline: Puedo acceder a las subsecciones haciendo click en la navegacion superior
        When I go to <section> using the navigation bar
        Examples:
            | section    |
            | Suscripciones    |
            | Cursos   |
            | Mentorías  |
            | Eventos |
            | Blog |
            | Recursos |
        #Then I'm redirected to the right page

    
    Scenario: Courses are presented correctly to potential customers
        When I go to Cursos using the navigation bar
        And selecciono Introduccion al Testing
        Then Compro curso

    @skip
    Scenario: Users can select a plan when signing up
        Given I navigate to thefreerangetester.github.io
        When I select Elegir Plan
        Then I can validate the options in the checkout page