package src.model;

import src.visitor.OrderVisitor;

/**
 * Represents an order placed outside California.
 *
 * Stores the order information and delegates
 * the total amount calculation to a Visitor.
 */

public class NonCaliforniaOrder implements Order {
  private double orderAmount;
  private double totalAmount = 0.0;
  private int index;

  public NonCaliforniaOrder() {
  }

  /**
   * Creates a non-California order with
   * its base amount.
   */
  public NonCaliforniaOrder(int inp_index, double inp_orderAmount) {
    index = inp_index;
    orderAmount = inp_orderAmount;
  }
  public double getOrderAmount() {
    return orderAmount;
  }

  public void setOrderAmount(double orderAmount) {
    this.orderAmount = orderAmount;
  }

  /**
   * Accepts a Visitor responsible for
   * calculating the total amount.
   */
  public void accept(OrderVisitor v) {
    totalAmount= v.visit(this);
  }

  /**
   * Returns the total amount calculated
   * by the Visitor.
   */
  public double getTotalAmount() {
    return totalAmount;
  }
  public String toString() {
    return "Order "+ index + ": (NonCalifornia Order)";
  }
}
