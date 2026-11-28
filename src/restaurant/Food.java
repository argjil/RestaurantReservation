package restaurant;

public class Food extends MenuItem {

    private String category;

    public Food(int id, String name,
                double price, String category) {

        super(id, name, price);
        this.category = category;
    }

    @Override
    public void displayItem() {
        System.out.println(
                id + ". " + name +
                        " | " + price + " EUR" +
                        " | " + category
        );
    }
}