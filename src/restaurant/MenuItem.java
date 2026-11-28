
package restaurant;

import java.io.Serializable;

public abstract class MenuItem implements Serializable {

    private static final long serialVersionUID = 1L;

    protected int id;
    protected String name;
    protected double price;

    public MenuItem(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public abstract void displayItem();
}
