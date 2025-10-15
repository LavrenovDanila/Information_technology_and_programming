#Задание 1

def greet(name):
    print(f"Привет {name}!!!!")

#greet(input("Введите имя: "))

def square(number):
    result = number * number
    print(f"Квадрат числа {number} будет равен: {result}")

#square(int(input("Введите число: ")))


number1 = int(input("Введите первое число: ")) 
number2 = int(input("Введите второе число: ")) 
def max_of_two(x, y):
    if x > y:
        print(f"Большее число: {x}")
    elif x < y:
        print(f"Большее число: {y}")
    else:
        print("Числа равны")

max_of_two(number1, number2)