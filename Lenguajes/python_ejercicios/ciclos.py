"""   Vamos a emepzar con ciclos condicionales
Que es un cliclo ?

    Ciclo If/else
    if (condicion) código si la condición es TRUE
    else código si la condición es FALSE 
    Importante : La indetacion = space ( ) """

calificacion = 100

if calificacion >= 90:
    print("Calificacion : A")
elif calificacion >= 80:
    print("Calificacion : B")
elif calificacion >= 70:
    print("Calificacion : C")
else:
    print("Calificacion : F - Reprobado")
    
    
print("================== SWITCH ==========================")

"El switch se pone con la palabra reservada match"

dia = "Sabado"
match dia:
    case "Lunes":
        print("Inicio de semana")
    case "Viernes":
        print("Viernes de Party")
    case "Sabado":
        print("Sabado de gloria")
    case "Domingo":
        print("Domingo de descanso")
    case _: #Este seria el defauld (case_)
        print("Dia entre semana o el dia no existe chavo")


print("================== Operadores logicos ==========================")

edad=17;
tiene_id = True;

if edad >= 18 and tiene_id:
    print("Puedes entrar a la fiesta")
else:
    print("No puedes entrar a la fiesta")



print("======== Verificador de Acceso ========")

edad = int(input("Ingresa tu edad: "))
tiene_id = input("¿Tienes identificación? (si/no): ")

if edad >= 18 and tiene_id == "si":
    print("Acceso permitido")
elif edad >= 18 and tiene_id == "no":
    print("Eres mayor de edad pero necesitas identificación")
else:
    print("Acceso denegado, eres menor de edad")


