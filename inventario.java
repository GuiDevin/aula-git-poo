package POO;

import javax.swing.*;

public class inventario {
    String[] lista = new String[5];

    public String adicionarItem() {
        for (int i = 0; i < lista.length; i++) {
            lista[i] = JOptionPane.showInputDialog("qual o item" + (i + 1));


        }
        return lista[4];
    }

    public void mostrarItens() {
        for (int i = 0; i < lista.length; i++) {
            System.out.println("o item " + (i + 1) + ":" + lista[i]);

        }
    }
}


