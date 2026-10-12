import java.util.ArrayList;

public class CustomerLister {
    public static void main(String[] args) {
        ArrayList<String> customerName = new ArrayList<>();
        customerName.add("Cathy");
        customerName.add("Ben");
        customerName.add("Jorge");
        customerName.add("Wanda");
        customerName.add("Freddie");

        for (int index = 0; index < customerName.size(); index++) {
            System.out.println(customerName.get(index));
        }

        ArrayList<Double> customerBalance = new ArrayList<>();
        customerBalance.add(125.50);
        customerBalance.add(89.25);
        customerBalance.add(240.00);
        customerBalance.add(56.75);
        customerBalance.add(310.10);

        for (int index = 0; index < customerBalance.size(); index++) {
            System.out.println(customerBalance.get(index));
        }
    }
}
