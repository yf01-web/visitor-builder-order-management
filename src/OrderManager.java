package src;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
//import com.sun.java.swing.plaf.windows.*;

import src.builder.CalOrderBuilder;
import src.builder.CanOrderBuilder;
import src.builder.NonCalOrderBuilder;
import src.builder.OverseasOrderBuilder;
import src.builder.UIBuilder;
import src.builder.UIDirector;
import src.model.CaliforniaOrder;
import src.model.CanadianOrder;
import src.model.NonCaliforniaOrder;
import src.model.Order;
import src.model.OverseasOrder;
import src.visitor.OrderVisitor;

public class OrderManager extends JFrame {
  public static final String GET_TOTAL = "Get Total";
  public static final String CREATE_OR_EDIT_ORDER = "Create or Edit Order";
  public static final String EXIT = "Exit";
  public static final String EDIT = "Edit";
  public static final String DELETE = "Delete";
  public static final String CA_ORDER = "California Order";
  public static final String CAN_ORDER = "Canadian Order";
  public static final String NON_CA_ORDER = "Non California Order";
  public static final String OVERSEAS_ORDER = "Overseas Order";


  private JComboBox<String> cmbOrderType;
  private JLabel lblOrderType;
  private JLabel lblTotal, lblTotalValue;
  private JButton createOrEditOrderButton;
  private JButton editButton;
  private JPanel orderPricingPanel;
  private DefaultListModel<Order> orderListModel;
  private JList<Order> orderList;
  private OrderVisitor objVisitor;
  

  /*
  Initializes the application window,
  creates the Visitor instance and builds
  all graphical components.
   */ 
  public OrderManager() {
    
    super("Visitor-Builder-Pattern - Example");

    //Create the visitor instance
    objVisitor = new OrderVisitor();

    // Configure available order types.
    cmbOrderType = new JComboBox<String>();
    cmbOrderType.addItem(" ");
    cmbOrderType.addItem(OrderManager.CA_ORDER);
    cmbOrderType.addItem(OrderManager.NON_CA_ORDER);
    cmbOrderType.addItem(OrderManager.OVERSEAS_ORDER);
    cmbOrderType.addItem(OrderManager.CAN_ORDER);

    lblOrderType = new JLabel("Order Type:");
    lblTotal = new JLabel("Result:");
    lblTotalValue = new JLabel("Click Create or GetTotal Button");

    // Create application command buttons.
    JButton getTotalButton = new JButton(OrderManager.GET_TOTAL);
    getTotalButton.setMnemonic(KeyEvent.VK_G);

    createOrEditOrderButton = new JButton();
    createOrEditOrderButton.setText("Create Order");
    createOrEditOrderButton.setActionCommand(OrderManager.CREATE_OR_EDIT_ORDER);
    createOrEditOrderButton.setMnemonic(KeyEvent.VK_C);

    JButton exitButton = new JButton(OrderManager.EXIT);
    exitButton.setMnemonic(KeyEvent.VK_X);


    // Create the button handler
    ButtonHandler objButtonHandler = new ButtonHandler(this);

    getTotalButton.addActionListener(objButtonHandler);
    createOrEditOrderButton.addActionListener(objButtonHandler);
    exitButton.addActionListener(objButtonHandler);
    cmbOrderType.addActionListener(objButtonHandler);

    //****************************************************
    orderPricingPanel = new JPanel();

    JLabel lblSetOrderType = new JLabel("Select a Order Type:");

    orderPricingPanel.add(lblSetOrderType);

    //****************************************************
    JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
    buttonsPanel.add(createOrEditOrderButton);
    buttonsPanel.add(getTotalButton);
    buttonsPanel.add(exitButton);

    //****************************************************
    // Build the left panel containing
    // order configuration controls.
    JPanel orderFormPanel = new JPanel(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(5, 5, 5, 5);
    gbc.fill = GridBagConstraints.HORIZONTAL;

    gbc.gridx = 0;
    gbc.gridy = 0;
    orderFormPanel.add(lblOrderType, gbc);

    gbc.gridx = 1;
    gbc.gridy = 0;
    orderFormPanel.add(cmbOrderType, gbc);

    gbc.gridx = 0;
    gbc.gridy = 1;
    gbc.gridwidth = 2;
    orderFormPanel.add(orderPricingPanel, gbc);

    gbc.gridx = 0;
    gbc.gridy = 2;
    gbc.gridwidth = 1;
    orderFormPanel.add(lblTotal, gbc);

    gbc.gridx = 1;
    gbc.gridy = 2;
    orderFormPanel.add(lblTotalValue, gbc);

    gbc.gridx = 0;
    gbc.gridy = 3;
    gbc.gridwidth = 2;
    orderFormPanel.add(buttonsPanel, gbc);

    //****************************************************
    // Build the right panel that displays
    // the created orders.
    JPanel orderDetailsPanel = new JPanel(new GridBagLayout());
    GridBagConstraints gbcOderDetails = new GridBagConstraints();

    JLabel orderListLabel = new JLabel("Order Details");
    orderListLabel.setHorizontalAlignment(SwingConstants.CENTER);
    orderListLabel.setFont(new Font("Arial", Font.BOLD, 16));

    gbcOderDetails.gridx = 0;
    gbcOderDetails.gridy = 0;
    gbcOderDetails.gridwidth = 1;
    gbcOderDetails.fill = GridBagConstraints.HORIZONTAL;
    gbcOderDetails.insets = new Insets(10, 10, 10, 10);
    orderDetailsPanel.add(orderListLabel, gbcOderDetails);

    orderListModel = new DefaultListModel<>();
    orderList = new JList<>(orderListModel);
    orderList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    orderList.setSelectedIndex(-1);
    orderList.setVisibleRowCount(10);

    JScrollPane orderListScroller = new JScrollPane(orderList);

    gbcOderDetails.gridx = 0;
    gbcOderDetails.gridy = 1;
    gbcOderDetails.fill = GridBagConstraints.BOTH;
    orderDetailsPanel.add(orderListScroller, gbcOderDetails);

    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

    editButton = new JButton(OrderManager.EDIT);
    JButton btnDelete = new JButton(OrderManager.DELETE);
    editButton.addActionListener(objButtonHandler);
    btnDelete.addActionListener(objButtonHandler);

    buttonPanel.add(editButton);
    buttonPanel.add(btnDelete);

    gbcOderDetails.gridx = 0;
    gbcOderDetails.gridy = 2;
    gbcOderDetails.fill = GridBagConstraints.NONE;
    gbcOderDetails.weightx = 0;
    gbcOderDetails.weighty = 0;
    orderDetailsPanel.add(buttonPanel, gbcOderDetails);

    //****************************************************
    Container contentPane = getContentPane();
    contentPane.add(orderFormPanel, BorderLayout.WEST);
    contentPane.add(orderDetailsPanel, BorderLayout.CENTER);
    try {
      //UIManager.setLookAndFeel(new WindowsLookAndFeel());
      SwingUtilities.updateComponentTreeUI(
        OrderManager.this);
    } catch (Exception ex) {
      System.out.println(ex);
    }
  }

  public static void main(String[] args) {
    JFrame frame = new OrderManager();

    frame.addWindowListener(new WindowAdapter() {
          public void windowClosing(WindowEvent e) {
            System.exit(0);
          }
        }
                           );

    //frame.pack();
    frame.setLocationRelativeTo(null);
    frame.setSize(600, 400);
    frame.setVisible(true);
  }

  /**
   * Replaces the current order configuration panel
   * with the one generated by the selected Builder.
   */

  public void displayNewUI(JPanel panel) {
    orderPricingPanel.removeAll();
    orderPricingPanel.add(panel);
    orderPricingPanel.validate();
    validate();
  }
  public void setTotalValue(String msg) {
    lblTotalValue.setText(msg);
  }

  public JLabel getLblTotalValue() {
    return lblTotalValue;
  }

  public OrderVisitor getOrderVisitor() {
    return objVisitor;
  }
  public String getOrderType() {
    return (String) cmbOrderType.getSelectedItem();
  }
  public JComboBox<String> getOrderTypeCtrl(){
    return cmbOrderType;
  }
  public void addOrderToList(Order order) {
    orderListModel.addElement(order);
  }

  public boolean emptyOrderList() {
    return orderListModel.isEmpty();
  }
  public int getSelectedIndex() {
    return orderList.getSelectedIndex();
  }
  public void removeOrderFromList(int index) {
    orderListModel.remove(index);
  }

  public void changeCreateOrderButtonText(String newText) {
    createOrEditOrderButton.setText(newText);
  }

  public void enableEditButton(boolean enable) {
    editButton.setEnabled(enable);
  }

} // End of class OrderManager

class ButtonHandler implements ActionListener {
  private static int orderCounter = 1;

  OrderManager objOrderManager;
  AllOrders allOrders = new AllOrders();
  UIBuilder builder;
  boolean editing = false;
  Order order;
  OrderVisitor visitor;
  /**
   * Processes all events generated by the GUI,
   * including creating orders, deleting orders,
   * calculating totals and changing the current
   * order configuration panel.
   */
  public void actionPerformed(ActionEvent e) {
    
    System.out.println("ActionCommand = " + e.getActionCommand());
    
    String totalResult = null;
    
    objOrderManager.getLblTotalValue().setForeground(Color.BLACK);

    if (e.getActionCommand().equals(OrderManager.EXIT)) {
      System.exit(0);
    }
    if (e.getActionCommand().equals(OrderManager.CREATE_OR_EDIT_ORDER)) {

      if(editing) {
        System.out.println("Editing Order");
        String orderType = order.getClass().getSimpleName();
        isEditingOrder(orderType, editing);
        objOrderManager.setTotalValue("Order Edited Successfully");
        editing = false;
        objOrderManager.changeCreateOrderButtonText("Create Order");
        objOrderManager.getOrderTypeCtrl().setEnabled(true); 
        objOrderManager.enableEditButton(true);
      }
      else{
            try{
              //get input values
            String orderType = objOrderManager.getOrderType();
            String strOrderAmount = builder.getOrderAmount();
            String strTax = builder.getTax();
            String strSH = builder.getSH();

            double dblOrderAmount = 0.0;
            double dblTax = 0.0;
            double dblSH = 0.0;

            if (strOrderAmount.trim().length() == 0) {
              strOrderAmount = "0.0";
            }
            if (strTax.trim().length() == 0) {
              strTax = "0.0";
            }
            if (strSH.trim().length() == 0) {
              strSH = "0.0";
            }

            dblOrderAmount = Double.parseDouble(strOrderAmount);
            dblTax = Double.parseDouble(strTax);
            dblSH = Double.parseDouble(strSH);

            //Don't allow negative values for order amount, tax or shipping and handling
            if(dblOrderAmount < 0.0 || dblTax < 0.0 || dblSH < 0.0){
              objOrderManager.getLblTotalValue().setForeground(Color.RED);
              objOrderManager.setTotalValue("Negative values are not allowed");
              return;
            }

            //Create the order
            order = createOrder(orderType, orderCounter, dblOrderAmount,dblTax, dblSH);

            //Get the Visitor
            visitor = objOrderManager.getOrderVisitor();

            //Accept the visitor instance

            order.accept(visitor);

            allOrders.add(order);
            objOrderManager.addOrderToList(order);

            objOrderManager.setTotalValue("Order " + orderCounter + " Created Successfully");
            orderCounter++;
            }catch (NullPointerException ex){
              objOrderManager.getLblTotalValue().setForeground(Color.RED);
              objOrderManager.setTotalValue("Please select an order type");  
            }
            catch (NumberFormatException ex){
              objOrderManager.getLblTotalValue().setForeground(Color.RED);
              objOrderManager.setTotalValue("Only numeric values are allowed");
            }
      }
      
    }
    if (e.getActionCommand().equals(OrderManager.GET_TOTAL)) {
      totalResult = String.valueOf(allOrders.getTotal());
      objOrderManager.setTotalValue(totalResult);
    }

    if(e.getActionCommand().equals(OrderManager.EDIT)) {
      if(objOrderManager.emptyOrderList()) {
        objOrderManager.setTotalValue("There aren't orders to edit");
      }
      else{
        if(objOrderManager.getSelectedIndex() == -1) {
          objOrderManager.getLblTotalValue().setForeground(Color.RED);
          objOrderManager.setTotalValue("Please select an order to edit");
          return;
       }
        objOrderManager.enableEditButton(false);
        objOrderManager.changeCreateOrderButtonText("Edit Order");
        int selectedIndex = objOrderManager.getSelectedIndex();
        objOrderManager.getOrderTypeCtrl().setEnabled(false);
        objOrderManager.setTotalValue("Editing Order " + (selectedIndex + 1));
        order = allOrders.getOrderObj(selectedIndex);
        String orderType = order.getClass().getSimpleName();

        BuilderFactory factory = new BuilderFactory();

        if (order instanceof CaliforniaOrder) {
            builder = factory.getUIBuilder(OrderManager.CA_ORDER);
        }
        else if (order instanceof CanadianOrder) {
            builder = factory.getUIBuilder(OrderManager.CAN_ORDER);
        }
        else if (order instanceof NonCaliforniaOrder) {
            builder = factory.getUIBuilder(OrderManager.NON_CA_ORDER);
        }
        else if (order instanceof OverseasOrder) {
            builder = factory.getUIBuilder(OrderManager.OVERSEAS_ORDER);
        }

        UIDirector director = new UIDirector(builder);
        director.build();
        objOrderManager.displayNewUI(builder.getOrderPanel());

        isEditingOrder(orderType, editing);
        
        editing = true;
        
      }
    } 
    
    if (e.getActionCommand().equals(OrderManager.DELETE)) {
      int selectedIndex = objOrderManager.getSelectedIndex();
      if (selectedIndex != -1) {
        objOrderManager.removeOrderFromList(selectedIndex);
        allOrders.remove(selectedIndex);
        objOrderManager.setTotalValue("Order Deleted Successfully");
      }else {
        objOrderManager.getLblTotalValue().setForeground(Color.RED);
        objOrderManager.setTotalValue("Please select an order to delete");
      }
    }
    if (e.getSource() == objOrderManager.getOrderTypeCtrl()){
      String selection = objOrderManager.getOrderType();
      if (!selection.equals(" ") ){
        BuilderFactory builderFactory = new BuilderFactory();
        builder = builderFactory.getUIBuilder(selection);
        UIDirector director = new UIDirector(builder);
        director.build();

        JPanel orderPanel = builder.getOrderPanel();
        objOrderManager.displayNewUI(orderPanel);
      }
    }
  }

  /**
   * Creates the corresponding Order object
   * according to the selected order type.
   */

  public Order createOrder(String orderType, int index, double orderAmount, double tax, double SH) {
    if (orderType.equalsIgnoreCase(OrderManager.CA_ORDER)) {
      return new CaliforniaOrder(index, orderAmount, tax);
    }
    if (orderType.equalsIgnoreCase(
      OrderManager.CAN_ORDER)) {
      return new CanadianOrder(index, orderAmount);
    }
    if (orderType.equalsIgnoreCase(OrderManager.NON_CA_ORDER)) {
      return new NonCaliforniaOrder(index, orderAmount);
    }
    if (orderType.equalsIgnoreCase(
          OrderManager.OVERSEAS_ORDER)) {
      return new OverseasOrder(index, orderAmount, SH);
    }
    return null;
  }

  
  public void isEditingOrder(String orderType, boolean status) {
    if(orderType.equals(OrderManager.CA_ORDER.replace(" ", ""))) {
          
          CaliforniaOrder orderCA = (CaliforniaOrder) order;
          CalOrderBuilder calBuilder = (CalOrderBuilder) builder;
          if(!status) {
            
            System.out.println("Editing California Order Before");
            calBuilder.setOrderAmount(String.valueOf(orderCA.getOrderAmount()));
            calBuilder.setTax(String.valueOf(orderCA.getAdditionalTax()));
          }
          else {
            
            orderCA.setOrderAmount(Double.parseDouble(calBuilder.getOrderAmount()));
            orderCA.setAdditionalTax(Double.parseDouble(calBuilder.getTax()));
            orderCA.accept(visitor);
            
        }
          
  }
  if(orderType.equals(OrderManager.CAN_ORDER.replace(" ", ""))) {
    

    CanadianOrder orderCAN = (CanadianOrder) order; 
    CanOrderBuilder canBuilder = (CanOrderBuilder) builder;

    if(!status) {
      canBuilder.setOrderAmount(String.valueOf(orderCAN.getOrderAmount()));
    }
    else {
      orderCAN.setOrderAmount(Double.parseDouble(canBuilder.getOrderAmount()));
      orderCAN.accept(visitor);
    }
  }
  if(orderType.equals(OrderManager.NON_CA_ORDER.replace(" ", ""))) {
    
    NonCaliforniaOrder orderNonCA = (NonCaliforniaOrder) order;
    NonCalOrderBuilder nonCalBuilder = (NonCalOrderBuilder) builder;

    if(!status) {
      nonCalBuilder.setOrderAmount(String.valueOf(orderNonCA.getOrderAmount()));
    }
    else {
      orderNonCA.setOrderAmount(Double.parseDouble(nonCalBuilder.getOrderAmount()));
      orderNonCA.accept(visitor);
    }

  }
  if(orderType.equals(OrderManager.OVERSEAS_ORDER.replace(" ", ""))) {
   
    OverseasOrder orderOverseas = (OverseasOrder) order;
    OverseasOrderBuilder overseasBuilder = (OverseasOrderBuilder) builder;

    if(!status) {
      overseasBuilder.setOrderAmount(String.valueOf(orderOverseas.getOrderAmount()));
      overseasBuilder.setSH(String.valueOf(orderOverseas.getAdditionalSH()));
    }
    else {
      orderOverseas.setOrderAmount(Double.parseDouble(overseasBuilder.getOrderAmount()));
      orderOverseas.setAdditionalSH(Double.parseDouble(overseasBuilder.getSH()));
      orderOverseas.accept(visitor);
    }
    
  }
  }


  public ButtonHandler() {
  }
  public ButtonHandler(OrderManager inObjOrderManager) {
    objOrderManager = inObjOrderManager;
  }



} // End of class ButtonHandler

class BuilderFactory {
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

