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
 * Declares the visit operations supported by
 * each concrete order type.
 *
 * This interface defines the Visitor pattern contract.
 *
 * @author Yeison Alexander Farfan Peralta
 * @author Sebastian Felipe Rojas French
 */

public interface VisitorInterface {
  public double visit(NonCaliforniaOrder nco);
  public double visit(CaliforniaOrder co);
  public double visit(OverseasOrder oo);
  public double visit(CanadianOrder cao);
}
