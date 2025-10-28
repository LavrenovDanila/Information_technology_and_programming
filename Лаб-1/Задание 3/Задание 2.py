#Задание 2

def write_file():
    with open('user_input.txt', 'a', encoding='utf-8') as file:
        file.write(input("Введите текс который будет записан: "))
write_file()