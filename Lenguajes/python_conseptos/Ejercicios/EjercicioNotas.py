nota = int(input("Ingrese la nota: "))

if nota < 0 or nota > 100:
    print("La nota no es valida")
elif nota >= 90 and nota <= 100:
    print("Calificacion : A")
elif nota >= 80 and nota <= 89:
    print("Calificacion : B")
elif nota >= 70 and nota <= 79:
    print("Calificacion : C")
elif nota >= 60 and nota <= 69:
    print("Calificacion : D")
else:
    print("Calificacion : F - Reprobado")


# El codigo optimizado quedaria de esta forma :

nota = int(input("Ingrese la nota: "))

if nota < 0 or nota > 100:
    print("La nota no es válida")
elif nota >= 90: ## No es necesario verificar el límite superior, ya que se ha validado previamente     
    print("Calificación: A - Excelente")
elif 80 <= nota <= 89:
    print("Calificación: B - Bien")
elif 70 <= nota <= 79:
    print("Calificación: C - Regular")
elif 60 <= nota <= 69:
    print("Calificación: D - Suficiente")
else:
    print("Calificación: F - Reprobado")