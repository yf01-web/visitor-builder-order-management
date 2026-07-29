package src.model;

import src.visitor.OrderVisitor;

/**
 * Defines the contract for all order types in the system.
 *
 * Every order must be able to accept a Visitor and provide
 * its calculated total amount.
 */
public interface Order {
  public void accept(OrderVisitor v);
  public double getTotalAmount();
}
