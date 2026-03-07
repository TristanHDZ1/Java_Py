print("\nHello word\n")

#Variables
nombre = "Javier"
edad = 22
altura = 1.75
peso = 83


print("Mi nombre es " + nombre + " tengo " + str(edad) + " años , mido " + str(altura) + " y peso " + str(peso) + " kg.")

#Para saber el tipo de dato 
print(type(nombre)) #String
print(type(edad)) #Int
print(type(altura)) #Float
print(type(peso)) #Float

print("=============== Ejercicio ====================")

nombreEjercicio = "Tristan Javier Cruz Hernandez"
edadEjercicio = 22
alturaEjercicio = 1.75
mascotaEjercicio = True
colorFav = "Verde"

print(f"Mi nombre es: {nombreEjercicio}")
print(f"Tengo: {edadEjercicio} años de edad")
print(f"Mido: {alturaEjercicio}")
print(f"Tengo mascota: {'Sí' if mascotaEjercicio else 'No'}")
print(f"Mi color favorito es: {colorFav}") # Con la f antes de las comillas se puede interpolar variables



print("\n=============== Operadores aritmeticos ====================\n")

a = 10
b = 5

print(f"Suma: {a + b}")
print(f"Resta: {a - b}")
print(f"Multiplicación: {a * b}")
print(f"División: {a / b}")
print(f"Módulo: {a % b}")
print(f"Potencia: {a ** b}")
print(f"Raiz cuadrada de a: {a ** 0.5}")



print("\n=============== Operadores comparacion ====================\n")

print(f"Mayor que: {a > b}")
print(f"Menor que: {a < b}")
print(f"Mayor o igual que: {a >= b}")
print(f"Menor o igual que: {a <= b}")
print(f"Igual a: {a == b}")
print(f"Diferente de: {a != b}")


# Ejercicio: Crea un programa en Python que:
# Pida al usuario su nombre
# Pida su año de nacimiento
# Calcule su edad (puedes usar 2025 como año actual)
# Muestre un mensaje como: "Hola Tristan, tienes 22 años y en 10 años tendrás 32"
nombre_usuario = input("Ingrese su nombre: ")
año_nacimiento = int(input("Ingrese su año de nacimiento: "))
edad = 2025 - año_nacimiento
print(f"Hola {nombre_usuario}, tienes {edad} años y en 10 años tendrás {edad + 10}.")