import java.util.*;

class Main {
    public static int[] factors(int n){
        int count = 0;
        int temp = n;

        for (int i = 1; i <= n; i++){
            if ((n % i) == 0){
                count++;
            }
        }

        int [] arr = new int[count];
        int curr = 0;
        for (int i = 1; i <= n; i++){
            if ((n % i) == 0){
                arr[curr] = i;
                curr++;
            }
        }

        return arr;
    }

    public static int total(int [] arr){
        int sum = 0;
        for (int x: arr){
            sum += x;
        }

        return sum;
    }

    public static int product(int [] arr){
        int prod = 1;
        for (int x: arr){
            prod *= x;
        }

        return prod;
    }

    public static int sum_of_squares(int [] arr){
        int sum = 0;
        for (int x: arr){
            sum += Math.pow(x, 2);
        }

        return sum;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = factors(n);
        System.out.println(total(arr));
        System.out.println(product(arr));
        System.out.println(sum_of_squares(arr)); 
    }   
}