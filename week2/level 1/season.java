class season {
    public static void seasons(int month, int day){

        boolean isSpring =
                (month == 3 && day >= 20) ||
                (month == 4) ||
                (month == 5) ||
                (month == 6 && day <= 20);

        if (isSpring) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }

    public static void main(String[] args){
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        seasons(month, day);
    }
}
