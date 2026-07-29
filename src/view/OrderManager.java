package src.view;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import src.controller.ButtonHandler;
import src.model.Order;
import src.visitor.OrderVisitor;

/**
 * 
 * Order Management System
 *
 * Course Project:
 * Software Architecture and Design Patterns
 * 
 * OrderManager is the main graphical user interface of the application.
 * It allows users to create, edit, delete and manage different types of
 * orders through a dynamic interface built using the Builder pattern.
 *
 * This class coordinates the interaction between the user interface,
 * the controller and the business logic.
 *
 * @author Yeison Alexander Farfan Peralta
 * @author Sebastian Felipe Rojas French
 */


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

