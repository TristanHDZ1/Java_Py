numero = int(input("Ingrese el numero: "))

if numero % 3 == 0 and numero % 5 == 0:
    print("FizzBuzz")
elif numero % 3 == 0:
    print("Fizz");
elif numero % 5 == 0:
    print("Buzz")
else:
    print("El numero que ingresaste es negativo")

# El numero 