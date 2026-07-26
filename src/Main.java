import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Task 1
        System.out.println("Task 1");
        System.out.print("Enter first word: ");
        String firstWord = scanner.nextLine();

        System.out.print("Enter second word: ");
        String secondWord = scanner.nextLine();

        if (checkAnagram(firstWord, secondWord)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }


        // Task 2
        System.out.println("\nTask 2");
        System.out.print("Enter array size: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];

        System.out.println("Enter numbers:");
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        System.out.print("Enter k: ");
        int k = scanner.nextInt();

        System.out.println("Answer: " + findKthSmallest(numbers, k));


        // Task 3
        System.out.println("\nTask 3");
        System.out.print("Enter array size: ");
        int medianSize = scanner.nextInt();

        int[] medianNumbers = new int[medianSize];

        System.out.println("Enter numbers:");
        for (int i = 0; i < medianSize; i++) {
            medianNumbers[i] = scanner.nextInt();
        }

        System.out.println("Median: " + findMedian(medianNumbers));


        // Task 4
        System.out.println("\nTask 4");
        System.out.print("Enter number of packages: ");
        int packageCount = scanner.nextInt();

        int[] weights = new int[packageCount];

        System.out.println("Enter package weights:");
        for (int i = 0; i < packageCount; i++) {
            weights[i] = scanner.nextInt();
        }

        System.out.print("Enter number of days: ");
        int days = scanner.nextInt();

        System.out.println("Minimum capacity: "
                + findCapacity(weights, days));

        scanner.close();
    }


    // Task 1
    public static boolean checkAnagram(String firstWord, String secondWord) {

        if (firstWord.length() != secondWord.length()) {
            return false;
        }

        char[] firstLetters = firstWord.toCharArray();
        char[] secondLetters = secondWord.toCharArray();

        sortLetters(firstLetters);
        sortLetters(secondLetters);

        for (int i = 0; i < firstLetters.length; i++) {
            if (firstLetters[i] != secondLetters[i]) {
                return false;
            }
        }

        return true;
    }


    public static void sortLetters(char[] letters) {

        for (int i = 0; i < letters.length - 1; i++) {

            for (int j = 0; j < letters.length - 1 - i; j++) {

                if (letters[j] > letters[j + 1]) {

                    char temp = letters[j];
                    letters[j] = letters[j + 1];
                    letters[j + 1] = temp;
                }
            }
        }
    }


    // Task 2
    public static int findKthSmallest(int[] numbers, int k) {

        sortNumbers(numbers);

        return numbers[k - 1];
    }


    public static void sortNumbers(int[] numbers) {

        for (int i = 0; i < numbers.length - 1; i++) {

            for (int j = 0; j < numbers.length - 1 - i; j++) {

                if (numbers[j] > numbers[j + 1]) {

                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }
    }


    // Task 3
    public static double findMedian(int[] numbers) {

        sortNumbers(numbers);

        int middle = numbers.length / 2;

        if (numbers.length % 2 == 1) {
            return numbers[middle];
        } else {
            return (numbers[middle - 1] + numbers[middle]) / 2.0;
        }
    }


    // Task 4
    public static int findCapacity(int[] weights, int days) {

        int left = weights[0];
        int right = 0;

        for (int weight : weights) {

            if (weight > left) {
                left = weight;
            }

            right = right + weight;
        }

        while (left < right) {

            int middle = (left + right) / 2;

            if (canShip(weights, days, middle)) {
                right = middle;
            } else {
                left = middle + 1;
            }
        }

        return left;
    }


    public static boolean canShip(int[] weights, int days, int capacity) {

        int currentWeight = 0;
        int usedDays = 1;

        for (int weight : weights) {

            if (currentWeight + weight <= capacity) {
                currentWeight = currentWeight + weight;
            } else {
                usedDays++;
                currentWeight = weight;
            }
        }

        return usedDays <= days;
    }
}