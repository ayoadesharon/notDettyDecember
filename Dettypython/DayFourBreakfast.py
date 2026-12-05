sum = 0 

for number in range(1,101):
    sum = sum + number
    
    if number % 5 == 0 :
        print(number)

print(sum)
