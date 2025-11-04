import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PaymentSystemGUI extends JFrame {

    private JTextField txtLastName, txtFirstName, txtSSN;
    private JComboBox<String> cmbDeveloperType;
    private JCheckBox chkBonus;
    private JTextArea txtOutput;
    private JButton btnCalculate;

    public PaymentSystemGUI() {
        super("Hua Dong Company Payment System");
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 1. Input Panel (North)
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));

        txtLastName = new JTextField(15);
        txtFirstName = new JTextField(15);
        txtSSN = new JTextField(15);

        String[] types = {"New Developer", "Junior Developer", "Senior Developer"};
        cmbDeveloperType = new JComboBox<>(types);

        chkBonus = new JCheckBox("New Product Profit (Grant Bonus $5,000 +)");

        inputPanel.add(new JLabel("Last Name:"));
        inputPanel.add(txtLastName);
        inputPanel.add(new JLabel("First Name:"));
        inputPanel.add(txtFirstName);
        inputPanel.add(new JLabel("SSN:"));
        inputPanel.add(txtSSN);
        inputPanel.add(new JLabel("Developer Type:"));
        inputPanel.add(cmbDeveloperType);
        inputPanel.add(new JLabel("Bonus Status:"));
        inputPanel.add(chkBonus);

        // 2. Button Panel (Center - Top)
        btnCalculate = new JButton("Calculate Annual Payment");
        btnCalculate.addActionListener(this::calculatePayment);

        // 3. Output Panel (Center - Bottom)
        txtOutput = new JTextArea(10, 40);
        txtOutput.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtOutput);

        // Add components to the frame
        add(inputPanel, BorderLayout.NORTH);
        add(btnCalculate, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null); // Center the window
        setVisible(true);
    }

    private void calculatePayment(ActionEvent e) {
        // Simple input validation
        if (txtLastName.getText().isEmpty() || txtFirstName.getText().isEmpty() || txtSSN.getText().isEmpty()) {
            txtOutput.setText("ERROR: Please fill in all basic information fields.");
            return;
        }

        // Gather input
        String lastName = txtLastName.getText();
        String firstName = txtFirstName.getText();
        String ssn = txtSSN.getText();
        String type = (String) cmbDeveloperType.getSelectedItem();
        boolean hasBonus = chkBonus.isSelected();

        // Use Employee reference to instantiate derived class objects
        // This is where Dynamic Polymorphism is set up
        Employee developer;

        switch (type) {
            case "New Developer":
                developer = new NewDeveloper(lastName, firstName, ssn);
                break;
            case "Junior Developer":
                developer = new JuniorDeveloper(lastName, firstName, ssn);
                break;
            case "Senior Developer":
                developer = new SeniorDeveloper(lastName, firstName, ssn);
                break;
            default:
                txtOutput.setText("ERROR: Invalid Developer Type selected.");
                return;
        }

        // Call the dynamically dispatched method
        // The correct getPaymentDetails() method is called based on the actual object type
        String result = developer.getPaymentDetails(hasBonus);

        txtOutput.setText(result);
    }

    public static void main(String[] args) {
        // Ensure GUI runs on the Event Dispatch Thread (standard Swing practice)
        SwingUtilities.invokeLater(PaymentSystemGUI::new);
    }
}