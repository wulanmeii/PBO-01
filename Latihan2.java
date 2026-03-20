import javax.swing.JOptionPane;

public class Latihan2 {
    public static void main(String[] args) {
        // Memunculkan kotak input
        String pelajaran = JOptionPane.showInputDialog("Anda sedang belajar apa?");
        
        // Memunculkan kotak pesan (hasil)
        JOptionPane.showMessageDialog(null, "Belajar " + pelajaran + " sangat mudah");
    }
}
    
