package vallegrande.edu.pe;

import vallegrande.edu.pe.controller.CalculadoraController;
import vallegrande.edu.pe.model.CalculadoraModel;
import vallegrande.edu.pe.view.CalculadoraView;

public class App {
    public static void main(String[] args) {
        CalculadoraModel model = new CalculadoraModel();
        CalculadoraView view = new CalculadoraView();
        CalculadoraController controller = new CalculadoraController(model, view);

        controller.iniciar();
    }
}
