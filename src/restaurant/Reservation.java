
package restaurant;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Reservation implements Serializable {

    private static final long serialVersionUID = 1L;

    private int reservationId;
    private User customer;
    private RestaurantTable table;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Order order;
    private boolean cancelled;

    public Reservation(int reservationId, User customer,
                       RestaurantTable table,
                       LocalDateTime startTime,
                       LocalDateTime endTime) {

        this.reservationId = reservationId;
        this.customer = customer;
        this.table = table;
        this.startTime = startTime;
        this.endTime = endTime;
        this.order = new Order();
        this.cancelled = false;
    }

    public int getReservationId() {
        return reservationId;
    }

    public User getCustomer() {
        return customer;
    }

    public RestaurantTable getTable() {
        return table;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public Order getOrder() {
        return order;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public void cancelReservation() {
        cancelled = true;
    }

    public void displayReservation() {
        System.out.println("\nReservation ID: " + reservationId);
        System.out.println("Customer: " + customer.getFullName());
        System.out.println("Table: " + table.getTableId());
        System.out.println("Start: " + startTime);
        System.out.println("End: " + endTime);
        System.out.println("Status: "
                + (cancelled ? "Cancelled" : "Active"));

        order.displayOrder();
    }
}
