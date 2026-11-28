
package restaurant;

import java.io.Serializable;

public class RestaurantTable implements Serializable {

    private static final long serialVersionUID = 1L;

    private int tableId;
    private int capacity;

    public RestaurantTable(int tableId, int capacity) {
        this.tableId = tableId;
        this.capacity = capacity;
    }

    public int getTableId() {
        return tableId;
    }

    public int getCapacity() {
        return capacity;
    }

    public void displayTable() {
        System.out.println("Table ID: " + tableId
                + " | Capacity: " + capacity + " people");
    }
}
