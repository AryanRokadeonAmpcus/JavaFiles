package javaDataTypes;

public class Calculator {
    public static void main(String[] args) {

        String customerName = "Rahul";

        int quantity = 5;

        float price = 150.50f;

        double discount = 10.0;

        boolean isMember = true;

        double total = quantity * price;

        double discountAmount = total * discount / 100;

        double finalAmount = total - discountAmount;

        if (isMember) {
            finalAmount = finalAmount - 100;
        }


        System.out.println("Customer: " + customerName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + price);
        System.out.println("Total: " + total);
        System.out.println("Discount: " + discountAmount);
        System.out.println("Member: " + isMember);
        System.out.println("Final Amount: " + finalAmount);
    }
}
