delivery= int(input("Enter delivery: "))


if(delivery<50):
    total=delivery * 160 + 5000
    print(total)

elif(delivery>=50 and delivery<=59):
    total=delivery * 200 + 5000
    print(total)

elif(delivery>=60 and delivery <= 69):
    total = delivery * 250 + 5000
    print(total)
    
elif (delivery>=70 and delivery <= 100):
    total = delivery * 500 + 5000
    print(total)

else:
    print("invalid")

