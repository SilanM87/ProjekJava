import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class ElectricityBillCalculator extends JFrame implements ActionListener {

    private static final double RATE_FIRST_200 = 0.30;
    private static final double RATE_ABOVE_200 = 0.50;
    private static final double DEFAULT_BILL_AMOUNT = 0.00;

    private JLabel nameLabel;
    private JLabel usageLabel;
    private JLabel billLabel;
    private JLabel totalBillLabel;
    private JLabel statusLabel;
    private JTextField nameField;
    private JTextField usageField;
    private JButton calculateButton;
    private JButton clearButton;

    public ElectricityBillCalculator() {
        setTitle("Electricity Bill Calculator");
        setSize(500, 380);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        nameLabel = new JLabel("Customer Name:");
        nameLabel.setBounds(40, 40, 150, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(200, 40, 250, 25);
        add(nameField);

        usageLabel = new JLabel("Electricity Usage (kWh):");
        usageLabel.setBounds(40, 85, 150, 25);
        add(usageLabel);

        usageField = new JTextField();
        usageField.setBounds(200, 85, 250, 25);
        add(usageField);

        billLabel = new JLabel("Total Bill (RM):");
        billLabel.setBounds(40, 140, 150, 25);
        add(billLabel);

        totalBillLabel = new JLabel(String.format("RM %.2f", DEFAULT_BILL_AMOUNT));
        totalBillLabel.setBounds(200, 140, 250, 25);
        add(totalBillLabel);

        calculateButton = new JButton("Calculate");
        calculateButton.setBounds(200, 190, 110, 30);
        calculateButton.addActionListener(this);
        add(calculateButton);

        clearButton = new JButton("Clear");
        clearButton.setBounds(340, 190, 110, 30);
        clearButton.addActionListener(this);
        add(clearButton);

        statusLabel = new JLabel("Waiting for calculation...");
        statusLabel.setBounds(40, 250, 420, 25);
        add(statusLabel);
    }

    public static double calculateBill(double usage) {
        if (usage <= 200) {
            return usage * RATE_FIRST_200;
        }
        return (200 * RATE_FIRST_200) + ((usage - 200) * RATE_ABOVE_200);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == calculateButton) {
            handleCalculate();
        } else if (e.getSource() == clearButton) {
            handleClear();
        }
    }

    private void handleCalculate() {
        String name = nameField.getText().trim();
        String usageText = usageField.getText().trim();

        totalBillLabel.setText(String.format("RM %.2f", DEFAULT_BILL_AMOUNT));

        if (name.isEmpty() || usageText.isEmpty()) {
            statusLabel.setText("Error: Please enter the customer name "
                    + "and electricity usage.");
            return;
        }

        try {
            double usage = Double.parseDouble(usageText);

            if (usage < 0) {
                statusLabel.setText("Error: Electricity usage cannot be negative.");
                return;
            }

            double bill = calculateBill(usage);
            totalBillLabel.setText(String.format("RM %.2f", bill));
            statusLabel.setText("Bill calculated successfully for " + name + ".");
        } catch (NumberFormatException ex) {
            statusLabel.setText("Error: Electricity usage must be a number.");
        }
    }

    private void handleClear() {
        nameField.setText("");
        usageField.setText("");
        totalBillLabel.setText(String.format("RM %.2f", DEFAULT_BILL_AMOUNT));
        statusLabel.setText("Waiting for calculation...");
        nameField.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ElectricityBillCalculator().setVisible(true);
            }
        });
    }
}
