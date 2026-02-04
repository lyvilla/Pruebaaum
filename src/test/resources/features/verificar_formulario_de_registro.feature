#language: es
#Author: lisney villa

Característica: verificar el formulario de registro
  Yo como usuario de demoqa
  Necesito realizar un registro
  Para verificar el registro


    Escenario: Realizar registro
      Dado que el 'usuario' se encuentra en la pagina principal demoqa
      Cuando el usuario ingrese a la opcion forms
      Y diligencia el formulario con el archivo de excel
      Entonces debera ver el 'Student Registration Form'
