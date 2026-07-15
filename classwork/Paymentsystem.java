interface Payable
{
    void makePayment();
}

interface Taxable
{
    double calculateTax();
}

interface Loggable
{
    void logTransaction();
}

//----------------------------------------------------

class PayPalPayment implements Payable, Taxable, Loggable
{
    private String email;
    private String transactionId;
    private double amount;

    public PayPalPayment(String email, String transactionId, double amount)
    {
        this.email = email;
        this.transactionId = transactionId;
        this.amount = amount;
    }

    @Override
    public void makePayment()
    {
        System.out.println("----- PayPal Payment -----");
        System.out.println("Email          : " + email);
        System.out.println("Transaction ID : " + transactionId);
        System.out.println("Amount         : ₹" + amount);
        System.out.println("Payment Completed Successfully");
    }

    @Override
    public double calculateTax()
    {
        return amount * 0.10;      //10% Tax
    }

    @Override
    public void logTransaction()
    {
        System.out.println("Transaction Logged Successfully");
        System.out.println("Tax Amount : ₹" + calculateTax());
    }
}

//----------------------------------------------------

class UPIPayment implements Payable, Taxable, Loggable
{
    private String upiId;
    private String bankName;
    private double amount;

    public UPIPayment(String upiId, String bankName, double amount)
    {
        this.upiId = upiId;
        this.bankName = bankName;
        this.amount = amount;
    }

    @Override
    public void makePayment()
    {
        System.out.println("----- UPI Payment -----");
        System.out.println("UPI ID     : " + upiId);
        System.out.println("Bank Name  : " + bankName);
        System.out.println("Amount     : ₹" + amount);
        System.out.println("Payment Completed Successfully");
    }

    @Override
    public double calculateTax()
    {
        return amount * 0.05;      //5% Tax
    }

    @Override
    public void logTransaction()
    {
        System.out.println("Transaction Logged Successfully");
        System.out.println("Tax Amount : ₹" + calculateTax());
    }
}

//----------------------------------------------------

public class Paymentsystem
{
    public static void main(String[] args)
    {
        PayPalPayment paypal = new PayPalPayment(
                "satwik@gmail.com",
                "PP1001",
                5000);

        paypal.makePayment();
        System.out.println("Tax : ₹" + paypal.calculateTax());
        paypal.logTransaction();

        System.out.println();

        UPIPayment upi = new UPIPayment(
                "satwik@ybl",
                "State Bank of India",
                2500);

        upi.makePayment();
        System.out.println("Tax : ₹" + upi.calculateTax());
        upi.logTransaction();
    }
}