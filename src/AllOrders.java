package src;
import java.util.Vector;
import src.model.Order;

/**
 * 
 * Order Management System
 *
 * Course Project:
 * Software Architecture and Design Patterns
 * 
 * Stores and manages the collection of orders
 * created during the execution of the application.
 *
 * This class provides basic operations to add,
 * retrieve and remove orders from memory.
 *
 * @author Yeison Alexander Farfan Peralta
 * @author Sebastian Felipe Rojas French
 */

public class AllOrders {
    private Vector<Order> orderObjList;

    /**
     * Initializes the collection
     * of orders.
     */
    public AllOrders() {
        orderObjList = new Vector<Order>();
    }

    public Order getOrderObj(int index) {
        return orderObjList.get(index);
    }

    public void add(Order order) {
        orderObjList.add(order);
    }

    public void remove(int index) {
        orderObjList.remove(index);
    }

    /**
     * Calculates the accumulated total
     * of all stored orders.
     */
    public double getTotal(){
        double total = 0.0;
        for (Order order : orderObjList) {
            total += order.getTotalAmount();
        }
        return total;
    }
}
