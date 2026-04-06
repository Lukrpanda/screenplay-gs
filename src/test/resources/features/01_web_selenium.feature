# language: es
@web
Característica: Navegacion y validacion en Selenium.dev
  Como usuario
  Quiero navegar a la pagina de Selenium
  Para validar que carga correctamente

  Escenario: Caso 1 - Validar que la pagina de inicio carga y muestra el titulo esperado
    Dado que Luis esta listo para automatizar
    Cuando navega a la pagina de inicio de Selenium
    Entonces deberia ver que el titulo de la pestana es "Selenium"


    Escenario: Caso 2 - Verificar la navegacion a la seccion de Documentacion
    Dado que Luis esta listo para automatizar
    Y navega a la pagina de inicio de Selenium
    Cuando hace clic en el enlace de Documentacion
    Entonces deberia ver que la URL de la pagina contiene "documentation"

    Escenario: Caso 3 - Validar el flujo de busqueda en el sitio
    Dado que Luis esta listo para automatizar
    Y navega a la pagina de inicio de Selenium
    Cuando busca el termino "WebDriver" en el sitio
    Entonces deberia ver que la URL de la pagina contiene "webdriver"