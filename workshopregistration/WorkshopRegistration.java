
package workshopregistration;
import javax.swing.*;
import java.awt.*;

public class WorkshopRegistration {
static int totalFee ;
    
    public static void main(String[] args) {
        
     JFrame f = new JFrame("Workshop Registration");
        f.setLayout(new GridLayout(1, 3, 15, 5));

        JPanel p1 = new JPanel(new GridLayout(4, 1));
        JLabel participant = new JLabel("Participant name");
        JTextField name = new JTextField(20);
        JLabel workshopName = new JLabel("Workshops");
        String[] workshop = {"Robotics 150 TL", "Design 100 TL", "Coding 120 TL"};
        JComboBox<String> workshops = new JComboBox<>(workshop);
        workshops.setSelectedIndex(-1);

        p1.add(participant);
        p1.add(name);
        p1.add(workshopName);
        p1.add(workshops);

       
        JPanel p2 = new JPanel(new GridLayout(9, 1));
        JLabel session = new JLabel("Sessions");
        JRadioButton morning = new JRadioButton("Morning");
        JRadioButton afternoon = new JRadioButton("Afternoon");
        ButtonGroup group1 = new ButtonGroup();
        group1.add(morning);
        group1.add(afternoon);

        JLabel optional = new JLabel("Optional materials");
        JCheckBox option = new JCheckBox("Materials Kit (+30 TL)");
        JLabel total = new JLabel("Total Fee : " + totalFee + " TL");
        JButton confirm = new JButton("Confirm");
        JButton clear = new JButton("Clear");
        JLabel error = new JLabel("");

        p2.add(session);
        p2.add(morning);
        p2.add(afternoon);
        p2.add(optional);
        p2.add(option);
        p2.add(total);
        p2.add(confirm);
        p2.add(clear);
        p2.add(error);

        
        JPanel p3 = new JPanel(new BorderLayout(5, 5));
        JLabel summary = new JLabel("Registration Summary");
        JTextArea area = new JTextArea();
        area.setEditable(false);
        JScrollPane scroll = new JScrollPane(area);

        p3.add(summary, BorderLayout.NORTH);
        p3.add(scroll, BorderLayout.CENTER);

        
        workshops.addActionListener(e -> {
            int index = workshops.getSelectedIndex();
            if (index == -1) {
                totalFee = 0;
            } else {
                if (index == 0) totalFee = 150;
                else if (index == 1) totalFee = 100;
                else if (index == 2) totalFee = 120;

                if (option.isSelected()) {
                    totalFee += 30;
                }
            }
            total.setText("Total Fee : " + totalFee + " TL");
        });

        option.addActionListener(e -> {
            int index = workshops.getSelectedIndex();
            if (index == -1) {
                totalFee = 0;
            } else {
                if (index == 0) totalFee = 150;
                else if (index == 1) totalFee = 100;
                else if (index == 2) totalFee = 120;

                if (option.isSelected()) {
                    totalFee += 30;
                }
            }
            total.setText("Total Fee : " + totalFee + " TL");
        });

        confirm.addActionListener(e -> {
            if (name.getText().trim().isEmpty()) {
                error.setText("Enter a name.");
                return;
            }
            if (workshops.getSelectedIndex() == -1) {
                error.setText("Select a workshop.");
                return;
            }
            if (!morning.isSelected() && !afternoon.isSelected()) {
                error.setText("Select a session.");
                return;
            }

            error.setText("");
            String selectedWorkshop = workshops.getSelectedItem().toString().split(" ")[0];
            String selectedSession = morning.isSelected() ? "Morning" : "Afternoon";
            String kitChoice = option.isSelected() ? "Yes" : "No";

            area.setText(
                "Name: " + name.getText().trim() + "\n" +
                "Workshop: " + selectedWorkshop + "\n" +
                "Session: " + selectedSession + "\n" +
                "Materials kit: " + kitChoice + "\n" +
                "Total fee: " + totalFee + " TL"
            );
        });

        clear.addActionListener(e -> {
            name.setText("");
            workshops.setSelectedIndex(-1);
            group1.clearSelection();
            option.setSelected(false);
            error.setText("");
            area.setText("");
            totalFee = 0;
            total.setText("Total Fee : 0 TL");
        });

        f.add(p1);
        f.add(p2);
        f.add(p3);
        f.setSize(800, 350);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);   
        
        
    }
    
}
