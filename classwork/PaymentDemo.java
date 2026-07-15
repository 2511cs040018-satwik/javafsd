interface Payable
{
    void makePayment(double amount);
    void paymentStatus();
}

class PayPalPayment implements Payable
{
    private String email;
    private double amount;

    public PayPalPayment(String email, double amount)
    {
        this.email = email;
        this.amount = amount;
    }

    @Override
    public void makePayment(double amount)
    {
        System.out.println("----- PayPal Payment -----");
        System.out.println("Email ID : " + email);
        System.out.println("Amount : ₹" + amount);
    }

    @Override
    public void paymentStatus()
    {
        System.out.println("Payment Successful through PayPal");
    }

    public void displayPayPalDetails()
    {
        System.out.println("Stored Amount : ₹" + amount);
    }
}

class UPIPayment implements Payable
{
    private String upiId;
    private double amount;

    public UPIPayment(String upiId, double amount)
    {
        this.upiId = upiId;
        this.amount = amount;
    }

    @Override
    public void makePayment(double amount)
    {
        System.out.println("----- UPI Payment -----");
        System.out.println("UPI ID : " + upiId);
        System.out.println("Amount : ₹" + amount);
    }

    @Override
    public void paymentStatus()
    {
        System.out.println("Payment Successful through UPI");
    }

    public void displayUPIDetails()
    {
        System.out.println("Stored Amount : ₹" + amount);
    }
}

public class PaymentDemo
{
    public static void main(String[] args)
    {
        PayPalPayment paypal = new PayPalPayment("satwik@gmail.com", 2500);

        paypal.makePayment(2500);
        paypal.paymentStatus();
        paypal.displayPayPalDetails();

        System.out.println();

        UPIPayment upi = new UPIPayment("satwik@ybl", 1500);

        upi.makePayment(1500);
        upi.paymentStatus();
        upi.displayUPIDetails();

        System.out.println();

        Payable p1 = new PayPalPayment("user1@gmail.com", 5000);
        p1.makePayment(5000);
        p1.paymentStatus();

        System.out.println();

        Payable p2 = new UPIPayment("user2@oksbi", 3000);
        p2.makePayment(3000);
        p2.paymentStatus();
    }
}