import java.util.Random;


class Height {
    public static int mean(int [] heights){
        int sum = 0;
        for (int height : heights){
            sum += height;
        }

        return (sum/heights.length);
    }

    public static int min(int [] heights){
        int min = 251;

        for (int height: heights){
            min = Math.min(min, height);
        }

        return min;
    }

    public static int max(int [] heights){
        int max = -1;

        for (int height: heights){
            max = Math.max(max, height);
        }

        return max;
    }

    public static void main(String args[]){
        int [] heights = new int[10];
        Random r = new Random();

        for (int i = 0; i < heights.length; i++){
            heights[i] = r.nextInt(101) + 150;
        }

        System.out.println("Mean: " + mean(heights));
        System.out.println("Min: " + min(heights));
        System.out.println("Max: " + max(heights));
    }
}