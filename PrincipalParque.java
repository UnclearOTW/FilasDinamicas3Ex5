package view;

import controller.ParqueController;
import controller.Fila;
import model.Cliente;

public class PrincipalParque {
    public static void main(String[] args) {
        Fila<Cliente> fila = new Fila<>();
        for (int i = 1; i <= 30; i++) {
            String nome = "Pessoa" + i;
            int idade = (int) (Math.random() * (40 - 10 + 1)) + 10;
            double altura = 1.35 + Math.random() * (2.00 - 1.35);
            fila.insert(new Cliente(nome, idade, altura));
        }
        ParqueController pc = new ParqueController();
        pc.brinquedo(fila);
    }
}
