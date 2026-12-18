package encapsulation.ex1;

public class Mobile {
    private String brand;
    private int price;

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setPrice(int price) {
        this.price = price;
    }


    public String getBrand() {
        return brand;

    }

    public int getPrice() {
        return price;

    }

    public static void main(String[] args) {

        Mobile m1 = new Mobile();
        m1.setPrice(123);
        m1.setBrand("Xiamoi");

        System.out.println(m1.getPrice());
        System.out.println(m1.getBrand());
    }
}
