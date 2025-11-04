import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class kontrolki_mu extends JFrame {

    private JTextField poleWieku;
    private JCheckBox akceptacja;
    private JButton zatwierdz;

    public kontrolki_mu() {
        super("Formularz Weryfikacji");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());
        this.setSize(300, 150);

        JLabel etykietaWiek = new JLabel("Podaj wiek:");
        poleWieku = new JTextField(10);
        akceptacja = new JCheckBox("Akceptuję regulamin");
        zatwierdz = new JButton("Zatwierdź");

        zatwierdz.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int wiek = Integer.parseInt(poleWieku.getText());
                    boolean zaakceptowany = akceptacja.isSelected();

                    if (wiek >= 18 && zaakceptowany) {
                        JOptionPane.showMessageDialog(
                                null,
                                "Rejestracja pomyślna!",
                                "Sukces",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    } else {
                        JOptionPane.showMessageDialog(
                                null,
                                "Wymagany wiek 18+ i akceptacja regulaminu!",
                                "Błąd",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Wprowadź poprawny wiek (liczbę całkowitą)!",
                            "Błąd danych",
                            JOptionPane.WARNING_MESSAGE
                    );
                }
            }
        });
        
        this.add(etykietaWiek);
        this.add(poleWieku);
        this.add(akceptacja);
        this.add(zatwierdz);

        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(kontrolki_mu::new);
    }
}
