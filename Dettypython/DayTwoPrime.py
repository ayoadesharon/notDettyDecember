number = int(input("Enter number: "))

count = 0

for factor in range(1, number + 1):

    if number % factor == 0:
        count += 1

if count == 2:
    print("It is a prime number")
else:
    print("It is not a prime number")
