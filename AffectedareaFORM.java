
import javax.swing.*;
import java.awt.*;

public class AffectedareaFORM {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createForm());
    }

    public static void createForm() {

        JFrame frame = new JFrame("Affected Areas Management");
        frame.setSize(700, 750);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        Color burgundy = new Color(145, 55, 55);
        Color background = new Color(245, 246, 243);
        Color green = new Color(52, 78, 65);

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(burgundy);
        header.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));

        JLabel title = new JLabel("Affected Areas Management");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Trebuchet MS", Font.BOLD, 25));

        JLabel subtitle = new JLabel(
            "Register disaster-affected locations and requirements"
        );
        subtitle.setForeground(Color.WHITE);

        header.add(title);
        header.add(subtitle);

        JPanel form = new JPanel(new GridLayout(8, 2, 12, 15));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JTextField areaField = new JTextField();
        JTextField disasterField = new JTextField();
        JTextField populationField = new JTextField();
        JTextField severityField = new JTextField();
        JTextField foodField = new JTextField();
        JTextField waterField = new JTextField();
        JTextField medicineField = new JTextField();
        JTextField teamField = new JTextField();

        JTextField[] fields = {
            areaField, disasterField, populationField, severityField,
            foodField, waterField, medicineField, teamField
        };

        String[] labels = {
            "Area Name", "Disaster Type", "Population", "Severity (1-5)",
            "Food Required", "Water Required", "Medicines Required",
            "Rescue Teams Required"
        };

        for (int i = 0; i < labels.length; i++) {
            JLabel label = new JLabel(labels[i]);
            label.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
            label.setForeground(green);

            form.add(label);
            form.add(fields[i]);
        }

        JButton addButton = new JButton("Add Area");
        addButton.setFont(new Font("Trebuchet MS", Font.BOLD, 15));
        addButton.setBackground(burgundy);
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel bottom = new JPanel();
        bottom.setBackground(background);
        bottom.add(addButton);

        addButton.addActionListener(e -> {

            try {
                String name = areaField.getText().trim();
                String disaster = disasterField.getText().trim();

                for (JTextField field : fields) {
                    if (field.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(
                            frame, "Please fill in all fields."
                        );
                        return;
                    }
                }

                int population = Integer.parseInt(populationField.getText().trim());
                int severity = Integer.parseInt(severityField.getText().trim());
                int food = Integer.parseInt(foodField.getText().trim());
                int water = Integer.parseInt(waterField.getText().trim());
                int medicines = Integer.parseInt(medicineField.getText().trim());
                int teams = Integer.parseInt(teamField.getText().trim());

                if (name.isEmpty() || disaster.isEmpty() ||
                    population <= 0 || severity < 1 || severity > 5 ||
                    food < 0 || water < 0 || medicines < 0 || teams < 0) {

                    JOptionPane.showMessageDialog(
                        frame, "Please enter valid values."
                    );
                    return;
                }

                Affectedarea area = new Affectedarea(
                    name, disaster, population, severity,
                    food, water, medicines, teams
                );

                // SAVE DIRECTLY TO THE SHARED DATASTORE
                DataStore.affectedAreas.add(area);

                JOptionPane.showMessageDialog(
                    frame,
                    "Area saved successfully!\n"
                    + "Area: " + area.areaName
                    + "\nPriority: " + area.calculatePriority()
                    + "\nTotal areas saved: "
                    + DataStore.affectedAreas.size()
                );

                for (JTextField field : fields) {
                    field.setText("");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    frame,
                    "Enter valid whole numbers in all numeric fields."
                );
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                    frame,
                    "Could not save area: " + ex.getMessage()
                );
                ex.printStackTrace();
            }
        });

        JScrollPane scroll = new JScrollPane(form);
        scroll.setBorder(null);

        frame.add(header, BorderLayout.NORTH);
        frame.add(scroll, BorderLayout.CENTER);
        frame.add(bottom, BorderLayout.SOUTH);

        frame.getContentPane().setBackground(background);
        frame.setVisible(true);
    }
}
