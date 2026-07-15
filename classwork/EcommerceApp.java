class Order {

    protected String orderId;
    protected double totalAmount;

    public Order(String orderId, double totalAmount) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
    }

    public void displayOrder() {
        System.out.println("Order ID : " + orderId);
        System.out.println("Amount : " + totalAmount);
    }

    public double calculateDiscount() {
        return totalAmount * 0.05;
    }
}

class PremiumOrder extends Order {

    private String membership;

    public PremiumOrder(String orderId, double totalAmount, String membership) {
        super(orderId, totalAmount);
        this.membership = membership;
    }

    @Override
    public void displayOrder() {
        super.displayOrder();
        System.out.println("Membership : " + membership);
    }

    @Override
    public double calculateDiscount() {
        return 530;
    }
}

public class EcommerceApp {

    public static void main(String[] args) {

        // Parent class reference, Parent object
        Order o1 = new Order("ORD100", 3000);

        // Parent class reference, Child object
        Order o2 = new PremiumOrder("ORD101", 6000, "Silver");

        System.out.println("Parent Object");
        o1.displayOrder();
        System.out.println("Discount : " + o1.calculateDiscount());

        System.out.println();

        System.out.println("Child Object using Parent Reference");
        o2.displayOrder();
        System.out.println("Discount : " + o2.calculateDiscount());
    }
}