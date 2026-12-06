import javax.swing.*;
import java.awt.GridLayout;

public class CinemaBooking {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            /* Creating Frame */
            JFrame f = new JFrame("Cinema Ticket Booking");

            /* Creating Panel */
            JPanel p = new JPanel(new GridLayout(0, 2, 15, 15));
            p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            /* Input components */
            String[] movies = {"Avatar", "Interstellar", "Dune", "Oppenheimer", "Inception"};
            JComboBox<String> movie = new JComboBox<>(movies);
            JTextField tickets = new JTextField();
            JCheckBox popcorn = new JCheckBox("Add Popcorn (+4€)");

            /* Buttons */
            JButton calculate = new JButton("Calculate");
            JButton clear = new JButton("Clear");

            /* Output */
            JLabel total = new JLabel("Total: 0.0€");

            /* Adding everything to the panel */
            p.add(new JLabel("Select Movie:"));
            p.add(movie);
            p.add(new JLabel("Number of Tickets:"));
            p.add(tickets);
            p.add(new JLabel("Extras:"));
            p.add(popcorn);
            p.add(calculate);
            p.add(clear);
            p.add(total);

            /* Calculation of the total cost */
            calculate.addActionListener(e -> {
                try {
                    int n = Integer.parseInt(tickets.getText().trim());
                    if (n <= 0) throw new NumberFormatException(); // Less than 1 ticket is invalid

                    double sum = n * 8.0;
                    if (popcorn.isSelected()) sum += 4;

                    total.setText("Total: " + sum + "€");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(f, "Enter a valid number of tickets!",
                            "Error", JOptionPane.WARNING_MESSAGE);
                }
            });

            /* Resetting all options to default */
            clear.addActionListener(e -> {
                movie.setSelectedIndex(0);
                tickets.setText("");
                popcorn.setSelected(false);
                total.setText("Total: 0.0€");
            });

            /* Setup and show the window */
            f.setContentPane(p);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.pack();
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
