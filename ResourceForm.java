import javax.swing.*;
import java.awt.*;

public class ResourceForm {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(ResourceForm::createForm);
    }

    public static void createForm() {
        JFrame frame = new JFrame("Manage Resources");
        frame.setSize(650, 520);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        Color burgundy = new Color(145, 55, 55);
        Color background = new Color(245, 246, 243);
        Color green = new Color(52, 78, 65);

        JLabel title = new JLabel("Manage Available Resources", JLabel.CENTER);
        title.setOpaque(true);
        title.setBackground(burgundy);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
        title.setPreferredSize(new Dimension(650, 75));

        JPanel form = new JPanel(new GridLayout(4, 2, 14, 18));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(35, 40, 35, 40));

        JTextField foodField = new JTextField();
        JTextField waterField = new JTextField();
        JTextField medicineField = new JTextField();
        JTextField teamField = new JTextField();
        JTextField[] fields = {foodField, waterField, medicineField, teamField};
        String[] labels = {"Food Stock", "Water Stock", "Medicines Stock", "Rescue Teams"};

        for (int i = 0; i < labels.length; i++) {
            JLabel label = new JLabel(labels[i]);
            label.setFont(new Font("Trebuchet MS", Font.BOLD, 15));
            label.setForeground(green);
            form.add(label);
            form.add(fields[i]);
        }

        if (DataStore.resource != null) {
            foodField.setText(String.valueOf(DataStore.resource.food));
            waterField.setText(String.valueOf(DataStore.resource.water));
            medicineField.setText(String.valueOf(DataStore.resource.medicines));
            teamField.setText(String.valueOf(DataStore.resource.rescueTeams));
        }

        JButton save = new JButton("Save Resources");
        save.setFont(new Font("Trebuchet MS", Font.BOLD, 15));
        save.setBackground(burgundy);
        save.setForeground(Color.WHITE);
        save.setFocusPainted(false);
        save.addActionListener(e -> {
            try {
                int food = Integer.parseInt(foodField.getText().trim());
                int water = Integer.parseInt(waterField.getText().trim());
                int medicines = Integer.parseInt(medicineField.getText().trim());
                int teams = Integer.parseInt(teamField.getText().trim());
                if (food < 0 || water < 0 || medicines < 0 || teams < 0) {
                    JOptionPane.showMessageDialog(frame, "Resource values cannot be negative.");
                    return;
                }
                DataStore.resource = new Resource(food, water, medicines, teams);
                JOptionPane.showMessageDialog(frame, "Resources saved successfully.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Enter valid whole numbers in all fields.");
            }
        });

        JPanel bottom = new JPanel();
        bottom.setBackground(background);
        bottom.add(save);
        frame.add(title, BorderLayout.NORTH);
        frame.add(form, BorderLayout.CENTER);
        frame.add(bottom, BorderLayout.SOUTH);
        frame.getContentPane().setBackground(background);
        frame.setVisible(true);
    }
}
