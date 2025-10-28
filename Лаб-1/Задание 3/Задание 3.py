#Задание 3

method = input("Выберите метиод чтения файла(напишите номер):\n1. Весь файл\n2. По строчно\n")
file = input("Укажите имя файла: ")
def read_file(method, file):
    try:
        with open(file , 'r') as file:
            if method == '1':
                print(file.read())
            else:
                def line_generator():
                    for line in file:
                        print(line.rstrip('\n'))
                line_generator()
    except FileNotFoundError:
        print(f"!!!ОШИБКА!!!\nФайл {file} не найден")


read_file(method, file)