package src.model;

import src.visitor.OrderVisitor;

/**
 * 
 * Order Management System
 *
 * Course Project:
 * Software Architecture and Design Patterns
 * 
 * Represents an order placed outside California
 *
 * This class supports Visitor operations.
 *
 * @author Yeison Alexander Farfan Peralta
 * @author Sebastian Felipe Rojas French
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
