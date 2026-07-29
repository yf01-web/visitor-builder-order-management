package src.model;

import src.visitor.OrderVisitor;

/**
 * 
 * Order Management System
 *
 * Course Project:
 * Software Architecture and Design Patterns
 * 
 * Represents an international order.
 * This order includes additional shipping and handling
 * charges and supports Visitor operations.
 *
 * @author Yeison Alexander Farfan Peralta
 * @author Sebastian Felipe Rojas French
 */

public class OverseasOrder implements Order {
  private double orderAmount;
  private double additionalSH;
  private double totalAmount = 0.0;
  private int index;

  public OverseasOrder() {
  }

  /**
   * Creates an overseas order with
   * its shipping and handling cost.
   */
  public OverseasOrder(int inp_index, double inp_orderAmount, double inp_additionalSH) {
    index = inp_index;
    orderAmount = inp_orderAmount;
    additionalSH = inp_additionalSH;
  }
  public double getOrderAmount() {
    return orderAmount;
  }

  /**
   * Returns the additional shipping
   * and handling cost.
   */
  public double getAdditionalSH() {
    return additionalSH;
  }

  public void setOrderAmount(double orderAmount) {
    this.orderAmount = orderAmount;
  }

  public void setAdditionalSH(double additionalSH) {
    this.additionalSH = additionalSH;
  }

  /**
   * Accepts a Visitor responsible for
   * calculating the order total.
   */
  public void accept(OrderVisitor v) {
    totalAmount=v.visit(this);
  }

  /**
   * Returns the total amount calculated
   * by the Visitor.
   */
  public double getTotalAmount() {
    return totalAmount;
  }
  public String toString() {
    return "Order "+ index + ": (Overseas Order)";
  }
}
