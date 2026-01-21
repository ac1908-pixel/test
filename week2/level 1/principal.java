class principal {
    public static void calculatePrincipal(float principal, float rate, float time){
        double interest = (principal * time * rate) / 100.0f;

        System.out.println("Prinipal: " + interest);
    }

    public static void main(String[] args){
        float principal = Float.parseFloat(args[0]);
        float rate = Float.parseFloat(args[1]);
        float time = Float.parseFloat(args[2]);

        calculatePrincipal(principal, rate, time);
    }
}