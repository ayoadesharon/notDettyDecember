def main():
    numbers = [1, 2, 3, 4, 5]
    print(find_index(numbers, 3))  

def find_index(numbers, value_to_find):
    for index in range(len(numbers)):
        if numbers[index] == value_to_find:
            return index
    return -1

   main()

