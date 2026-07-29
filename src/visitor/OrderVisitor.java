package src.visitor;

import src.model.CaliforniaOrder;
import src.model.CanadianOrder;
import src.model.NonCaliforniaOrder;
import src.model.OverseasOrder;

/**
 * 
 * Order Management System
 *
 * Course Project:
 * Software Architecture and Design Patterns
 * 
 * Implements the Visitor pattern to calculate
 * the total value of each concrete order type.
 *
 * Different calculations are performed depending
 * on the order implementation.
 *
 * @author Yeison Alexander Farfan Peralta
 * @author Sebastian Felipe Rojas French
 */

public class OrderVisitor implements VisitorInterface {
  public OrderVisitor() {
  }

  public double visit(NonCaliforniaOrder inp_order) {
    return inp_order.getOrderAmount();
  }
  public double visit(CanadianOrder inp_order) {
    return inp_order.getOrderAmount();
  }
  public double visit(CaliforniaOrder inp_order) { return inp_order.getOrderAmount() + inp_order.getAdditionalTax(); }
  public double visit(OverseasOrder inp_order) { return inp_order.getOrderAmount() + inp_order.getAdditionalSH(); }

}
