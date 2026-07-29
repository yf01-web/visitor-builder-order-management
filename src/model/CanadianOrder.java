package src.model;

import src.visitor.OrderVisitor;

/**
 * Represents an order placed in Canada.
 *
 * Stores the order information and delegates
 * the total amount calculation to a Visitor.
 */

public class CanadianOrder implements Order {
    private double orderAmount;
    private double totalAmount = 0.0;
    private int index;

    public CanadianOrder(){}

    /**
     * Creates a Canadian order with its
     * base amount.
     */
    public CanadianOrder(int inp_index, double inp_orderAmount){
        index = inp_index;
        orderAmount = inp_orderAmount;
    }
    public double getOrderAmount() { return orderAmount; }

    public void setOrderAmount(double orderAmount) {
        this.orderAmount = orderAmount;
    }

    /**
     * Accepts a Visitor that calculates
     * the total amount for this order.
     */

    public void accept(OrderVisitor v) {
        totalAmount=v.visit(this);
    }

    /**
     * Returns the total amount calculated
     * by the Visitor.
     */
    
    public double getTotalAmount() { return totalAmount; }
    public String toString() {
        return "Order "+ index + ": (Canadian Order)";
    }
}
