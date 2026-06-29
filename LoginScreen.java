import javax.swing.*;
import java.awt.*;

public class LoginScreen {
    public static void main(String[] args) {
        // 1. Membuat JFrame dengan judul dan ukuran
        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 2. Membuat JPanel dengan GridLayout (3 Baris, 2 Kolom)
        JPanel panel = new JPanel(new GridLayout(3, 2));

        // Komponen GUI
        JLabel lblUser = new JLabel("Username:");
        JTextField txtUser = new JTextField();
        JLabel lblPass = new JLabel("Password:");
        JTextField txtPass = new JTextField();
        JLabel lblEmpty = new JLabel("");
        JButton btnLogin = new JButton("Login");

        // Menambahkan komponen ke panel
        panel.add(lblUser);
        panel.add(txtUser);
        panel.add(lblPass);
        panel.add(txtPass);
        panel.add(lblEmpty);
        panel.add(btnLogin);

        // 3. Controller (Listener Lambda)
        btnLogin.addActionListener(e -> {
            String username = txtUser.getText();
            String password = txtPass.getText();

            // LOGIKA KEAMANAN (IF-ELSE)
            // Mengecek apakah input sesuai dengan data admin
            if (username.equals("admin") && password.equals("12345")) {
                JOptionPane.showMessageDialog(frame, "Login Berhasil! Selamat Datang!");
            } else {
                JOptionPane.showMessageDialog(frame, "Login Gagal! Periksa kembali data Anda!");
            }
        });

        // Menambahkan panel ke frame dan menampilkan
        frame.add(panel);
        frame.setLocationRelativeTo(null); // Agar muncul di tengah layar
        frame.setVisible(true);
    }
}
