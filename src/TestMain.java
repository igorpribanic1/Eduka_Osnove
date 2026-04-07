public class TestMain {
    public static void main(String[] args) {

        if(args.length == 3) {
            String p1 = args[0];
            String p2 = args[1];
            int p3 = Integer.parseInt(args[2]);

            System.out.printf("P1 = %s, P2 = %s; P3 = %d", p1, p2, p3);
        } else {
            System.out.printf("Nema parametara");
        }
    }
}
