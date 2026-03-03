package view;

import model.Funcionario;
import service.CalculadoraRescisao;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaPrincipal extends JFrame {

    private JTextField txtNome, txtSalario, txtMeses;
    private JRadioButton rbJusta, rbSemJusta;
    private JButton btnCalcular;
    private JTextArea resultado;

    public TelaPrincipal() {
        setTitle("Calculadora de Rescisão");
        setSize(400, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(20, 20, 100, 25);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(150, 20, 200, 25);
        add(txtNome);

        JLabel lblSalario = new JLabel("Salário:");
        lblSalario.setBounds(20, 60, 100, 25);
        add(lblSalario);

        txtSalario = new JTextField();
        txtSalario.setBounds(150, 60, 200, 25);
        add(txtSalario);

        JLabel lblMeses = new JLabel("Meses trabalhados:");
        lblMeses.setBounds(20, 100, 150, 25);
        add(lblMeses);

        txtMeses = new JTextField();
        txtMeses.setBounds(150, 100, 200, 25);
        add(txtMeses);

        rbJusta = new JRadioButton("Com justa causa");
        rbJusta.setBounds(20, 140, 150, 25);
        add(rbJusta);

        rbSemJusta = new JRadioButton("Sem justa causa");
        rbSemJusta.setBounds(200, 140, 150, 25);
        add(rbSemJusta);

        ButtonGroup group = new ButtonGroup();
        group.add(rbJusta);
        group.add(rbSemJusta);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(130, 180, 120, 30);
        add(btnCalcular);

        resultado = new JTextArea();
        resultado.setBounds(20, 230, 330, 150);
        add(resultado);

        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String nome = txtNome.getText();
                double salario = Double.parseDouble(txtSalario.getText());
                int meses = Integer.parseInt(txtMeses.getText());
                boolean justa = rbJusta.isSelected();

                Funcionario f = new Funcionario(nome, salario, meses, justa);
                CalculadoraRescisao calc = new CalculadoraRescisao();

                double total = calc.calcularTotal(f);

                resultado.setText("Total da Rescisão: R$ " + total);
            }
        });
    }

    public static void main(String[] args) {
        new TelaPrincipal().setVisible(true);
    }
}