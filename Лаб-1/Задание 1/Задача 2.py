#Задача 2
number1 = int(input("Введите первое число: ")) 
number2 = int(input("Введите второе число: ")) 

def comparison():
    if number1 > number2:
        print(f"Большее число: {number1}")
    elif number1 < number2:
        print(f"Большее число: {number2}")
    else:
        print("Числа равны")

comparison()
