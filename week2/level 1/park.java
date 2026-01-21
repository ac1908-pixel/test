class park {

    public static float calculateRounds(int... sides){
        return (sides[0] + sides[1] + sides[2]) / 5;
    }
    public static void main(String[] args){
        int side1 = Integer.parseInt(args[0]), side2 = Integer.parseInt(args[1]), side3 = Integer.parseInt(args[2]);

        System.out.println("Rounds: " + calculateRounds(side1, side2, side3));
    }
}