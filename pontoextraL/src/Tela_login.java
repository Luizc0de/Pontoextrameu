import javax.swing.*;
public class Tela_login {
    JFrame window = new JFrame("Login");
    JLabel userLabel = new JLabel("Usuário:");
    JTextField userText = new JTextField(20);
    JLabel passwordLabel = new JLabel("Senha:");
    JPasswordField passwordText = new JPasswordField(20);
    JButton loginButton = new JButton("Login");
    JLabel wallpaper = new JLabel(new ImageIcon(getClass().getResource("/wallpaperRE.jpg")));

    Tela_login() {
        window.setSize(500, 594);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(null);
        window.setResizable(false);
        window.setLocationRelativeTo(null);
        wallpaper.setBounds(-100, 0, 738, 594);
        wallpaper.setVisible(true);

        userLabel.setBounds(140, 255, 55, 25);
        userLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        userLabel.setOpaque(true);
        userLabel.setBackground(java.awt.Color.WHITE);
        window.add(userLabel);

        userText.setBounds(200, 255, 165, 25);
        window.add(userText);

        passwordLabel.setBounds(140, 340, 42, 25);
        passwordLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        passwordLabel.setOpaque(true); 
        passwordLabel.setBackground(java.awt.Color.WHITE);
        window.add(passwordLabel);

        passwordText.setBounds(200, 340, 165, 25);
        window.add(passwordText);

        loginButton.setBounds(210, 410, 80, 25);
        window.add(loginButton);
        loginButton.addActionListener(e -> {
            authenticate();
        });
        
        window.add(wallpaper);
        window.setVisible(true);
       
    }
    private void authenticate(){
            String user = userText.getText();
            String password = new String(passwordText.getPassword());
            if (user.equals("admin") && password.equals("admin123")) {
                window.dispose();
                new Tela_inicial();
            } else {
                JOptionPane.showMessageDialog(window, "Usuário ou senha incorretos. Tente novamente.");
            }
    }
}
