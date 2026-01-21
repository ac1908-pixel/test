import java.util.*;

class Otp{
    public static int generateotp(){
        return (int)(Math.random() * (999999 - 100000 + 1)) + 100000;
    }

    public static boolean unique(int [] arr){
        for (int i = 0; i < 1000; i++){
            for (int j = 0; j < 1000; j++){
                if (arr[i] == arr[j] && i != j){
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String args[]){ 
        int [] arr = new int[1000];

        for (int i = 0; i < 1000; i++){
            arr[i] = generateotp();    
        }

    
        System.out.println(unique(arr));
        int i = 0;

        while (unique(arr)){
            System.out.println(i);
            i++;
        }

    }
}