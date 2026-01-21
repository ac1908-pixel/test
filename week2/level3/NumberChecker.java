import java.util.Scanner;


class NumberChecker{
    public static int digits(int n){
        int count = 0;
        while (n > 0){
            count++;
            n /= 10;
        }

        return count; 
    }

    public static int[] digits_array(int n){
        int count = digits(n);

        int[] digits = new int[count];
        int temp = n;
        for (int i = 0; i < count; i++){
            digits[i] = temp % 10;
            temp = temp / 10;
        }

        return digits;
    }

    public static boolean duck(int n){
        int [] digits = digits_array(n);

        for (int digit: digits){
            if (digit != 0) {
                return true;
            }
        }

        return false;
    }

    public static boolean armstrong(int n){
        int [] digits = digits_array(n);
        int num = 0;

        for (int digit: digits){
            num += (int)Math.pow(digit, 3);
        }

        return num == n;
    }

    public static int sum(int n){
        int [] digits = digits_array(n);
        int sum = 0;

        for (int digit: digits){
            sum += digit;
        }

        return sum;
    }

    public static int sum_of_squares(int n){
        int [] digits = digits_array(n);
        int sum = 0;

        for (int digit: digits){
            sum += (int) Math.pow(digit, 2);
        }

        return sum;
    }

    public static void isHarshad(int number) {
        int originalNumber = number;
        int sum = 0;

        while (number != 0) {
            sum += number % 10;
            number = number / 10;
        }

        if (originalNumber % sum == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not a Harshad Number");
        }
    }

    public static int[][] frequency(int n){
        int [] digits = digits_array(n);
        int [][] freq = new int[10][2];

        for (int digit: digits){
            freq[digit][1] +=  1;
            freq[digit][0] = digit;
        }

        return freq;
    }

    public static int [] small_and_large(int n){
        int[] digits = digits_array(n);
        int largest = Integer.MIN_VALUE;
        int largest2 = Integer.MIN_VALUE + 1;
        int smallest = Integer.MAX_VALUE;
        int smallest2 = Integer.MAX_VALUE - 1;

        for (int digit: digits){
            largest = Math.max(largest, digit);
            if ((largest2 < digit) && (digit != largest)){
                largest2 = digit;
            }
            smallest = Math.min(smallest, digit);
            if ((smallest2 > digit) && (digit != smallest)){
                smallest2 = digit;
            }
        }

        return new int[] {largest, largest2, smallest, smallest2};

    }

    public static boolean prime(int n){
        for (int i = 2; i < n; i++){
            if ((n % i) == 0){
                return false;
            } 
        }

        return true; 
    }

    public static boolean neon(int n){
        int square = (int)Math.pow(n, 2);
        int [] digits = digits_array(square);
        int sum = 0;
        for (int digit: digits){
            sum += digit;
        }

        return sum == n;
    }

    public static boolean spy(int n){
        int [] digits = digits_array(n);
        int sum = 0;
        int product = 1;
        for (int digit: digits){
            sum += digit;
            product *= digit;
        }

        return sum == product;
    }

    public static boolean automorphic(int n){
        int [] digits = digits_array(n);
        int last_digit = ((int)Math.pow(n, 2) % (int)Math.pow(10, digits.length));

        return n == last_digit;
    }

    public static int[] reverse(int n){
        int [] digits = digits_array(n);

        int length = digits.length;
        int lp = 0, rp = length - 1;

        while (lp < rp) {
            int temp = digits[lp];
            digits[lp] = digits[rp];
            digits[rp] = temp;
            lp++;
            rp--;
        }

        return digits;

    }

    public static boolean palidrome(int n){
        int [] digits = digits_array(n);
        int lp = 0, rp = digits.length - 1;

        while (lp < rp){
            if (digits[lp] != digits[rp]) {
                return false;
            }
            lp++;
            rp--;
        }

        return true;
    }

    public static boolean buzz(int n){

        return ((n % 7) == 0) || ((n % 10) == 7);
    }

    public static int[] factors(int n) {
        n = Math.abs(n);
        if (n == 0) return new int[0];

        int count = 0;

        // First loop → count factors
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        // Second loop → store factors
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                factors[index++] = i;
            }
        }

        return factors;
    }

    public static int greatestFactor(int n) {
        int[] factors = factors(n);
        return factors[factors.length - 1]; // last element is largest 
    }

    public static int sumOfFactors(int n) {
        int[] factors = factors(n);
        int sum = 0;

        for (int f : factors) {
            sum += f;
        }

        return sum;
    }

    public static long productOfFactors(int n) {
        int[] factors = factors(n);
        long product = 1;

        for (int f : factors) {
            product *= f;
        }

        return product;
    }

    public static double productOfCubesOfFactors(int n) {
        int[] factors = factors(n);
        double product = 1;

        for (int f : factors) {
            product *= Math.pow(f, 3);
        }

        return product;
    }

    public static boolean isPerfectNumber(int n) {
        if (n <= 1) return false;

        int[] factors = factors(n);
        int sum = 0;

        for (int f : factors) {
            if (f != n) {
                sum += f;
            }
        }

        return sum == n;
    }

    public static boolean isAbundantNumber(int n) {
        if (n <= 0) return false;

        int[] factors = factors(n);
        int sum = 0;

        for (int f : factors) {
            if (f != n) {
                sum += f;
            }
        }

        return sum > n;
    }

    public static boolean isDeficientNumber(int n) {
        if (n <= 0) return false;

        int[] factors = factors(n);
        int sum = 0;

        for (int f : factors) {
            if (f != n) {
                sum += f;
            }
        }

        return sum < n;
    }

    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static boolean isStrongNumber(int n) {
        int temp = n;
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        }

        return sum == n;
    }

    public static boolean isStrongNumber(int n) {
        int temp = n;
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        }

        return sum == n;
    }



    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // System.out.println(digits(n));
        // System.out.println(duck(n));
        // System.out.println(armstrong(n));
        // int[] arr = small_and_large(n);

        System.out.println(sum(n));
        System.out.println(sum_of_squares(n));
        int[][] frequency = frequency(n);

        System.out.println("Frequencies: ");

        for (int i = 0; i < frequency.length; i++){
            System.out.println(frequency[i][1]);
        }

        int[] arr = reverse(n);
        System.out.println("Palindrome: ");
        System.out.println(palidrome(n));
    }
}