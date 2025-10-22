import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class InvoiceFrame extends JFrame {

    Invoice invoice = new Invoice();

    JPanel mainPnl;

    JPanel topPnl;
    JLabel label;

    JPanel middlePnl;
    JLabel productNameLabel;
    JTextField productNameField;
    JLabel productPriceLabel;
    JTextField productPriceField;
    JLabel productQuantityLabel;
    JTextField productQuantityField;

    JButton submit;
    JButton createInvoice;

    JPanel bottomPnl;
    JTextArea invoiceTextArea;
    JButton quit;
    JOptionPane quitConfirm;

    public InvoiceFrame() {
        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());

        createTopPanel();
        mainPnl.add(topPnl, BorderLayout.NORTH);

        createMiddlePanel();
        mainPnl.add(middlePnl, BorderLayout.CENTER);

        createBottomPanel();
        mainPnl.add(bottomPnl, BorderLayout.SOUTH);

        add(mainPnl);
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void createTopPanel(){
        topPnl = new JPanel();
        label = new JLabel("Invoice Creator");

        topPnl.add(label);
    }

    private void createMiddlePanel(){
        middlePnl = new JPanel();
        middlePnl.setLayout(new GridLayout(5,2));

        productNameLabel = new JLabel("Product Name: ");
        productNameField = new JTextField("Name");
        productPriceLabel = new JLabel("Product Price: ");
        productPriceField = new JTextField("1.00");
        productQuantityLabel = new JLabel("Product Quantity: ");
        productQuantityField = new JTextField("1");
        submit = new JButton("Submit Item");
        submit.addActionListener((ActionEvent _) -> {

            Product newProduct = new Product(productNameField.getText(), Double.parseDouble(productPriceField.getText()));
            Item newItem = new Item(newProduct,  Integer.parseInt(productQuantityField.getText()));

            invoice.addItem(newItem);

            productNameField.setText("");
            productPriceField.setText("");
            productQuantityField.setText("");

                });

        createInvoice = new JButton("Create Invoice");
        createInvoice.addActionListener((ActionEvent _) -> {
            String invoiceString = "INVOICE\nUser Address Here\n====================================\nItem          Qty      Price      Total \n";
            for(Item item : invoice.items){
                invoiceString += item.toString() + "\n";
            }
            invoiceString += ("====================================\nAMOUNT DUE:                   " + invoice.calculateTotal());
            invoiceTextArea.setText(invoiceString);
        });

        middlePnl.add(productNameLabel);
        middlePnl.add(productNameField);
        middlePnl.add(productPriceLabel);
        middlePnl.add(productPriceField);
        middlePnl.add(productQuantityLabel);
        middlePnl.add(productQuantityField);
        middlePnl.add(submit);
        middlePnl.add(createInvoice);

    }

    private void createBottomPanel(){
        bottomPnl = new JPanel();
        bottomPnl.setLayout(new BorderLayout());

        invoiceTextArea = new JTextArea(10, 30);
        invoiceTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(invoiceTextArea);
        bottomPnl.add(scrollPane, BorderLayout.NORTH);

        quit = new JButton("Quit");
        quitConfirm = new JOptionPane();
        quit.addActionListener((ActionEvent _) -> {
            int quitConfirmInt = JOptionPane.showConfirmDialog(quitConfirm, "Would you like to quit?", "Quit", JOptionPane.YES_NO_OPTION);
            if (quitConfirmInt == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        bottomPnl.add(quit, BorderLayout.SOUTH);
    }

}
