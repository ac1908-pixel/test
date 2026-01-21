class handshakes {
    public static int calculateHandshakes(int n){
        return (n * (n - 1)) / 2;
    }
    public static void main(String[] args){
        int n = Integer.parseInt(args[0]);

        System.out.println("Handshakes: "+ calculateHandshakes(n));

    }
}