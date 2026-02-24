import javax.swing.*;
import java.awt.*;

public class LifeLineER_GUI extends JFrame {

    private LifeLineER_Backend backend = new LifeLineER_Backend();
    private JTextArea displayArea;

    public LifeLineER_GUI() {

        setTitle("Patient Scheduling Service");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);// atcenter
        setLayout(new BorderLayout());

       
        JPanel header = new JPanel();
        header.setBackground(new Color(33, 150, 243));
        JLabel title = new JLabel("Patient Scheduling Dashboard");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.ITALIC, 28));
        header.add(title);

        add(header, BorderLayout.NORTH);

        
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(6, 1, 10, 10));
        sidebar.setBackground(new Color(45, 45, 45));
        sidebar.setPreferredSize(new Dimension(200, 0));

        JButton addBtn = createButton("Add Patient");
        JButton treatBtn = createButton("Treat Patient");
        JButton displayBtn = createButton("View Patients");
        JButton searchBtn = createButton("Search Patient");
        JButton exitBtn = createButton("Exit");

        sidebar.add(new JLabel("   MENU"));
        sidebar.add(addBtn);
        sidebar.add(treatBtn);
        sidebar.add(displayBtn);
        sidebar.add(searchBtn);
        sidebar.add(exitBtn);

        add(sidebar, BorderLayout.EAST);

        // MAIN CONTENT
        displayArea = new JTextArea();
        displayArea.setFont(new Font("Consolas", Font.PLAIN, 16));
        displayArea.setEditable(false);
        displayArea.setMargin(new Insets(20, 20, 20, 20));

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Patient Information"));

        add(scrollPane, BorderLayout.CENTER);

       

        addBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Enter ID:"));
                String name = JOptionPane.showInputDialog("Enter Name:");
                int severity = Integer.parseInt(JOptionPane.showInputDialog("Enter Severity (1-10):"));

                displayArea.setText(backend.addPatient(id, name, severity));

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input!");
            }
        });

        treatBtn.addActionListener(e ->
                displayArea.setText(backend.treatPatient())
        );

        displayBtn.addActionListener(e ->
                displayArea.setText(backend.displayPatients())
        );

        searchBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Patient ID:"));
                displayArea.setText(backend.searchPatient(id));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input!");
            }
        });

        exitBtn.addActionListener(e -> System.exit(0));
    }

   
    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(new Color(60, 63, 65));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new LifeLineER_GUI().setVisible(true)
        );
    }
}