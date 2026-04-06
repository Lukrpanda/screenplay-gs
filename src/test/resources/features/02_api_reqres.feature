# language: es
@api
Característica: Gestión de usuarios en ReqRes
  
  Escenario: Caso 4 - Listar usuarios y validar contenido
    Dado que Luis tiene acceso a la API de ReqRes
    Cuando consulta los usuarios de la pagina 2
    Entonces el codigo de respuesta deberia ser 200

  Escenario: Caso 5 - Crear un nuevo usuario
    Dado que Luis tiene acceso a la API de ReqRes
    Cuando crea un usuario con nombre "rodolfo" y trabajo "LT"
    Entonces el codigo de respuesta deberia ser 201

  Escenario: Caso 6 - Actualizar un usuario existente
    Dado que Luis tiene acceso a la API de ReqRes
    Cuando actualiza el usuario "2" con nombre "manuel" y trabajo "QA"
    Entonces el codigo de respuesta deberia ser 200