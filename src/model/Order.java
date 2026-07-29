package src.model;

import src.visitor.OrderVisitor;

/**
 * 
 * Order Management System
 *
 * Course Project:
 * Software Architecture and Design Patterns
 * 
 * Defines the common behavior for all order types.
 * Every concrete order must implement this interface
 * and provide support for the Visitor pattern.
 *
 * @author Yeison Alexander Farfan Peralta
 * @author Sebastian Felipe Rojas French
 */

public interface Order {
  public void accept(OrderVisitor v);
  public double getTotalAmount();
}
