package src;

/**
 * Defines the operations that can be performed
 * on each concrete type of order.
 *
 * Implementations of this interface represent
 * visitors in the Visitor design pattern.
 */

public interface VisitorInterface {
  public double visit(NonCaliforniaOrder nco);
  public double visit(CaliforniaOrder co);
  public double visit(OverseasOrder oo);
  public double visit(CanadianOrder cao);
}
