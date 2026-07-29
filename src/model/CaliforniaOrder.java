package src.model;

import src.visitor.OrderVisitor;

/**
 * 
 * Order Management System
 *
 * Course Project:
 * Software Architecture and Design Patterns
 * 
 * Represents an order placed within California.
 * This order includes an additional state tax
 * and supports Visitor operations.
 *
 * @author Yeison Alexander Farfan Peralta
 * @author Sebastian Felipe Rojas French
 */

public class CaliforniaOrder implements Order {
  private double orderAmount;
  private double additionalTax;
  private double totalAmount = 0.0;
  private int index;

  public CaliforniaOrder() {
  }

  /**
   * Creates a California order with its
   * base amount and additional tax.
   */
  public CaliforniaOrder(int inp_index, double inp_orderAmount, double inp_additionalTax) {
    index = inp_index;
    orderAmount = inp_orderAmount;
    additionalTax = inp_additionalTax;
  }
  public double getOrderAmount() {
    return orderAmount;
  }
  public double getAdditionalTax() {
    return additionalTax;
  }

  public void setOrderAmount(double orderAmount) {
    this.orderAmount = orderAmount;
  }

  public void setAdditionalTax(double additionalTax) {
    this.additionalTax = additionalTax;
  }

    /**
   * Accepts a Visitor that calculates the
   * total amount for this order.
   *
   * The calculated value is stored internally.
   */
  public void accept(OrderVisitor v) {
    totalAmount = v.visit(this);
  }

  /**
   * Returns the total amount calculated
   * by the Visitor.
   */
  public double getTotalAmount() {
    return totalAmount;
  }
  public String toString() {
    return "Order "+ index + ": (California Order)";
  }
}

