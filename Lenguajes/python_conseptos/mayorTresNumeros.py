""" Pide al usuario 3 números y muestra cuál es el mayor.
Entrada: 5, 9, 3   →  Salida: "El número mayor es: 9"
Entrada: 7, 7, 2   →  Salida: "El número mayor es: 7" """

print("Vamos a introducir 3 numeros y averiguar cual es el mayor")

numero1 = int(input("Dame el primer numero: "))
numero2 = int(input("Dame el segundo numero: "))
numero3 = int(input("Dame el tercer numero: "))


if numero1 >= numero2 and numero1 >= numero3:
    print(f"El numero mayor es {numero1}")
elif numero2 >= numero1 and numero2 >= numero3 :
    print(f"El numero mayor es {numero2}")

else :
    print(f"El numero mayor es {numero3}")
