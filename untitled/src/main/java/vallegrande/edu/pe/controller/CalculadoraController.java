package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.CalculadoraModel;
import vallegrande.edu.pe.view.CalculadoraView;

public class CalculadoraController {
    public CalculadoraView view;

    public CalculadoraController(CalculadoraModel model, CalculadoraView view) {
        this.view = view;

        // Eventos
        this.view.btnSumar.addActionListener(e -> {
            double n1 = Double.parseDouble(view.txtNum1.getText());
            double n2 = Double.parseDouble(view.txtNum2.getText());
            model.sumar(n1, n2);
            view.lblResultado.setText("Resultado: " + model.getResultado());
        });

        this.view.btnRestar.addActionListener(e -> {
            double n1 = Double.parseDouble(view.txtNum1.getText());
            double n2 = Double.parseDouble(view.txtNum2.getText());
            model.restar(n1, n2);
            view.lblResultado.setText("Resultado: " + model.getResultado());
        });

        this.view.btnMultiplicar.addActionListener(e -> {
            double n1 = Double.parseDouble(view.txtNum1.getText());
            double n2 = Double.parseDouble(view.txtNum2.getText());
            model.multiplicar(n1, n2);
            view.lblResultado.setText("Resultado: " + model.getResultado());
        });

        this.view.btnDividir.addActionListener(e -> {
            try {
                double n1 = Double.parseDouble(view.txtNum1.getText());
                double n2 = Double.parseDouble(view.txtNum2.getText());
                model.dividir(n1, n2);
                view.lblResultado.setText("Resultado: " + model.getResultado());
            } catch (ArithmeticException ex) {
                view.lblResultado.setText("Error: " + ex.getMessage());
            }
        });
    }

    public void iniciar() {
        view.setVisible(true);
    }
}
