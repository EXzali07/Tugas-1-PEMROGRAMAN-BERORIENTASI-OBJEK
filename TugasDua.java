import javax.swing.JOptionPane;

public class TugasDua {
    public static void main(String[] args) {
        String belajar = JOptionPane.showInputDialog(
                null,
                "Anda sedang belajar apa?",
                "Input",
                JOptionPane.QUESTION_MESSAGE
        );

        if (belajar != null) {
            JOptionPane.showMessageDialog(
                    null,
                    "Belajar " + belajar + " sangat mudah",
                    "Message",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}