package src.factory;

import src.builder.*;
import src.view.OrderManager;

public class BuilderFactory {
  public UIBuilder getUIBuilder(String str) {
    UIBuilder builder = null;
    if (str.equals(OrderManager.CA_ORDER)) {
      builder = new CalOrderBuilder();
    }
    if (str.equals(OrderManager.CAN_ORDER)) {
      builder = new CanOrderBuilder();
    }
    if (str.equals(OrderManager.NON_CA_ORDER)) {
      builder = new NonCalOrderBuilder();
    }
    if (str.equals(OrderManager.OVERSEAS_ORDER)) {
      builder = new OverseasOrderBuilder();
    }
    return builder;
  }
}
