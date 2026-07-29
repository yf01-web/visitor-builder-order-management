package src.visitor;

import src.model.CaliforniaOrder;
import src.model.CanadianOrder;
import src.model.NonCaliforniaOrder;
import src.model.OverseasOrder;

/**
 * Concrete Visitor responsible for calculating
 * the final amount of each order according to
 * its specific business rules.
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
