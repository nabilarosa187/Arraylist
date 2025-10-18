public class App {
    public static void main(String[] args) {
        //data bareng
        String [] item = {"bags","hat"};
        int [] prices = {100000,20000};
        int [] qty = {2,2};

        //cetak header
        System.err.printf("-%3s %-10s %-10s %-5s %-10s\n","No","item","price","qty","subtotal");
        System.out.println("------------------------------");

        int total = 0;
        for (int i = 0; i<item.length;i++) {
            int subtotal = prices[i] * qty[i];
            total += subtotal;
            System.out.printf("%-3d %-10s %-10d %-5d %-10d\n", (i + 1), item[i], prices[i], qty[i], subtotal);

        }
        System.out.println("------------------------------");
        System.out.printf("total %d\n",total);
    }
}
