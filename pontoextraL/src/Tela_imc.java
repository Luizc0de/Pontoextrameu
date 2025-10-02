import javax.swing.*;

public class Tela_imc {
    JFrame window = new JFrame("Calculadora de IMC");
    JLabel weightLabel = new JLabel("Peso (kg):");
    JTextField weightText = new JTextField(20);
    JLabel heightLabel = new JLabel("Altura (m):");
    JTextField heightText = new JTextField(20);
    JButton calculateButton = new JButton("Calcular IMC");
    JButton backButton = new JButton("Voltar");
    JLabel resultLabel = new JLabel(new ImageIcon(getClass().getResource("/pessoas.png")));


    Tela_imc() {
        window.setSize(500, 300);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(null);
        window.setResizable(false);
        window.setLocationRelativeTo(null);
     

        weightLabel.setBounds(40, 60, 80, 25);
        weightLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        weightLabel.setOpaque(true);
        weightLabel.setBackground(java.awt.Color.WHITE);
        window.add(weightLabel);

        weightText.setBounds(130, 60, 60, 25);
        window.add(weightText);

        heightLabel.setBounds(40, 120, 80, 25);
        heightLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        heightLabel.setOpaque(true); 
        heightLabel.setBackground(java.awt.Color.WHITE);
        window.add(heightLabel);

        heightText.setBounds(130, 120, 60, 25);
        window.add(heightText);

        backButton.setBounds(10, 10, 80, 25);
        window.add(backButton);

        calculateButton.setBounds(70, 180, 120, 25);
        window.add(calculateButton);
        calculateButton.addActionListener(e -> {
            try {
                double weight = Double.parseDouble(weightText.getText());
                double height = Double.parseDouble(heightText.getText());
                double imc = weight / (height * height);
                resultLabel.setText(String.format("Seu IMC é: %.2f", imc));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(window, "Por favor, insira valores numéricos válidos.");
            }
        });

        resultLabel.setBounds(200, 50, 130, 158);
        resultLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        resultLabel.setOpaque(true); 
        resultLabel.setBackground(java.awt.Color.WHITE);
        window.add(resultLabel);

        window.setVisible(true);
    }

   

}
