# Задание 1

import math
from datetime import datetime

a = int(input("Введите число: "))
    
def square_root():
    result = math.sqrt(a)
    current_time = datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    print(f"[{current_time}] Корень числа {a} равен: {result}")

square_root()