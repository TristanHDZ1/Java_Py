#Repite 5 veces (del 0 al 4)
for i in range(5):
    print(i)
# salida del 0,1,2,3,4

print("======== separacion ========")
#Del 1 al 5
for i in range(1,6):
    print(i)
# Salida  de 1,2,3,4,5

print("======== separacion ========")

#Del 0 al 10 de 2 en 2
for i in range(0,11,2):
    print(i)
#Salida 0,2,4,6,8,10


print("========= Ciclo While  =========")

""" A diferencia del ciclo for el ciclo while
se usa cuando un bucle debe correwr hasta que algo cambie ,
no con un numero fijo de veces """

contador = 0

while contador <= 5:
    print(contador)
    contador += 1 # contador = contador +1
#Salida 0,1,2,3,4,5

print("El error mas comun en el while es el ciclo infinito")

""" while contador <=5:
    print(contador)
    #Si aqui olvidamos el incremento se va al inifinito y mas alla """