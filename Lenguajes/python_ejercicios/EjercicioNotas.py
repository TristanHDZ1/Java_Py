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