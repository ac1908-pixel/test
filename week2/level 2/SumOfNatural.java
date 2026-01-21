import java.util.*;

class SumOfNatural{
    public static int sum(int n){
        if (n == 0){
            return 0;
        }

        return n + sum(n -1);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);


        int n = sc.nextInt();

        if (n < 0) {
            return;
        }

        int sum = sum(n);

        int calc = (n * (n + 1) / 2);

        if (sum == calc){
            System.out.print("True");
        } else {
            System.out.print("False");
        }
    }
}