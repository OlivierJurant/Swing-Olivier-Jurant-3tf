import javax.swing.*;
import java.awt.*;
class Main {
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            new PPO();
            new JComponent();
            new LayoutManagers();
            new Z_klawiatura();
            new JPanel();
            new Obrazki();
            new Z_mysz();
            new Z_przyciski();
            new Napisy();

        });
    }
}