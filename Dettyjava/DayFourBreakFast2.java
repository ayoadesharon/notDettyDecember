public class IndexFinder {

    public static void main(String[] args) {
        int[] numbers = {1, 4, 3, 7, 5};
        System.out.println(findIndex(numbers, 3)); 
    }

    public static int findIndex(int[] numbers, int valueToFind) {
        for (int index = 0; index < numbers.length; index++) {
            if (numbers[index] == valueToFind) {
                return index;
            }
        }
        return -1;
    }
}
