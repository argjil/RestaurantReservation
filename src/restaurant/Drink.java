package restaurant;

public class Drink extends MenuItem {

    private String size;

    public Drink(int id, String name,
                 double price, String size) {

        super(id, name, price);
        this.size = size;
    }

    @Override
    public void displayItem() {
        System.out.println(
                id + ". " + name +
                        " | " + price + " EUR" +
                        " | " + size
        );
    }
}