number1=1
number2=1

for x in range(100):
    if number1 < 100:
        print(number1)
        total= number1 + number2
        number1 = number2
        number2= total
