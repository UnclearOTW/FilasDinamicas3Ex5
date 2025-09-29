package controller;

import controller.Fila;
import model.Cliente;

public class ParqueController {
    public void brinquedo(Fila<Cliente> fila) {
        while (!fila.isEmpty()) {
            Cliente c = fila.remove();
            if (c.getIdade() > 16 && c.getAltura() > 1.60) {
                System.out.println(c.getNome() + " entrou no brinquedo");
            } else {
                String motivo = "";
                if (c.getIdade() <= 16) motivo += "idade insuficiente ";
                if (c.getAltura() <= 1.60) motivo += "altura insuficiente";
                System.out.println(c.getNome() + " não entrou: " + motivo);
            }
        }
    }
}
