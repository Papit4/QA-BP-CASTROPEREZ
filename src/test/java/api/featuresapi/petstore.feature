Feature: PetStore API Automation - User CRUD
  # Reto: Identificar entradas, capturar salidas y mostrar variables

  Background:
    * url 'https://petstore.swagger.io/v2'
    * def randomId = java.lang.System.currentTimeMillis()
    * def uniqueUsername = 'enrique_qa_' + randomId

  Scenario: CRUD Completo con captura de datos visible

    # 1. CREAR USUARIO (POST)
    Given path 'user'
    And request { "id": #(randomId), "username": "#(uniqueUsername)", "firstName": "Enrique", "lastName": "QA", "email": "enrique@test.com", "password": "123", "phone": "987", "userStatus": 1 }
    When method post
    Then status 200
    # CAPTURANDO SALIDA: El valor se guarda en la variable createdId
    * def createdId = response.message
    * print '--> ID_CAPTURADO_EN_SALIDA:', createdId

    # 2. BUSCAR USUARIO (GET)
    Given path 'user', uniqueUsername
    When method get
    Then status 200
    * def capturedUser = response.username
    * print '--> USERNAME_CAPTURADO:', capturedUser

    # 3. ACTUALIZAR (PUT)
    Given path 'user', uniqueUsername
    And request { "id": #(randomId), "username": "#(uniqueUsername)", "firstName": "Enrique Senior", "lastName": "QA", "email": "senior@test.com", "password": "123", "phone": "987", "userStatus": 1 }
    When method put
    Then status 200

    # 4. BUSCAR ACTUALIZADO (GET)
    Given path 'user', uniqueUsername
    When method get
    Then status 200
    # CAPTURA DE VARIABLES Y TEST
    * def updatedName = response.firstName
    * def updatedEmail = response.email
    And match updatedName == 'Enrique Senior'
    * print '--> NOMBRE_ACTUALIZADO_CAPTURADO:', updatedName
    * print '--> EMAIL_ACTUALIZADO_CAPTURADO:', updatedEmail

    # 5. ELIMINAR (DELETE)
    Given path 'user', uniqueUsername
    When method delete
    Then status 200
    * def deleteMsg = response.message
    * print '--> CONFIRMACION_ELIMINACION_USUARIO:', deleteMsg