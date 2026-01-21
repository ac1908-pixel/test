class positive {
    public static int ispositive(int i){
        if (i  == 0) {
            return 0;
        } else if (i > 0) {
            return 1;
        }else {
            return -1;
        }
    }
    public static void main(String[] args){
        int n = Integer.parseInt(args[0]);

        System.out.println(ispositive(n));

    }
}