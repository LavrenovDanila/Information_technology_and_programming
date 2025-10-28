
#Задание 1

method = input("Выберите метиод чтения файла(напишите номер):\n1. Весь файл\n2. По строчно\n")
def read_file(method):
    with open('example.txt', 'r') as file:
        if method == '1':
            print(file.read())
        else:
            def line_generator():
                for line in file:
                    print(line.rstrip('\n'))
            line_generator()

read_file(method)