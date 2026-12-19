// Role 6: Ashraf AlRashidi - 25100325
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel((String)UIManager.getSystemLookAndFeelClassName());
            }
            catch (Exception exception) {
                // empty catch block
            }
            ClinicSystem clinic = new ClinicSystem();
            clinic.loadSampleData();
            new ClinicGUI(clinic).setVisible(true);
        });
    }
}
