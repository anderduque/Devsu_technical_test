Feature: Gestion de usuarios en PetStore

  Background:
    * url apiBaseUrl
    * def System = Java.type('java.lang.System')
    * def timestamp = System.currentTimeMillis()
    * def username = 'automation_user_' + timestamp
    * def updatedUsername = username + '_updated'
    * def userPayload =
      """
      {
        "id": #(timestamp),
        "username": "#(username)",
        "firstName": "Anderson",
        "lastName": "Luque",
        "email": "anderson.luque@example.com",
        "password": "Secret123",
        "phone": "3001234567",
        "userStatus": 1
      }
      """

  @api @petstore @user
  Scenario: Crear, consultar, actualizar y eliminar un usuario
    Given path 'user'
    And request userPayload
    When method post
    Then status 200
    And match response.code == 200
    And print 'Salida crear usuario:', response

    Given path 'user', username
    When method get
    Then status 200
    And match response.username == username
    And match response.email == 'anderson.luque@example.com'
    And print 'Salida buscar usuario creado:', response

    * set userPayload.username = updatedUsername
    * set userPayload.email = 'anderson.updated@example.com'
    Given path 'user', username
    And request userPayload
    When method put
    Then status 200
    And match response.code == 200
    And print 'Salida actualizar usuario:', response

    Given path 'user', updatedUsername
    When method get
    Then status 200
    And match response.username == updatedUsername
    And match response.email == 'anderson.updated@example.com'
    And print 'Salida buscar usuario actualizado:', response

    Given path 'user', updatedUsername
    When method delete
    Then status 200
    And match response.code == 200
    And print 'Salida eliminar usuario:', response
