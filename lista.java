package POO;
import javax.swing.*;
import java.util.Arrays;

public class lista {
    public static void main(String[] args) {
        /*
        int[] listaDeNumerosInteiros = new int[50];


        for(int i = 0; i < listaDeNumerosInteiros.length; i++ ) {
            listaDeNumerosInteiros[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero inteiro"));
        }

        boolean vazio = true;
        for(int i = 0; i < listaDeNumerosInteiros.length; i++ ) {
            if (listaDeNumerosInteiros[i] == 0) {

            } else {
                vazio = false;
                break;
            }
        }

        if (vazio){
            System.out.println("vazio");
        } else {
            System.out.println("Não está vazio");
        }*/
        /*
        boolean cheio = true;
        for (int i = 0; i< listaDeNumerosInteiros.length; i++){
            if(listaDeNumerosInteiros[i] > 0 ) {

            }else{
                cheio = false;
                break;
            }
        }
        if(cheio) {
            System.out.println("Está preenchido");
        }else {
            System.out.println("Está vazio");

        }
        listaDeNumerosInteiros[listaDeNumerosInteiros.length -1] = 50;

        System.out.println(Arrays.toString(listaDeNumerosInteiros));



        //atividade 2//
        int numeros = Integer.parseInt(JOptionPane.showInputDialog("digite um numero"));
        int [] num = new int[numeros];
        int escolha = Integer.parseInt(JOptionPane.showInputDialog("digite um numero para verificar"));
        boolean cheio = false;

        for (int i = 0; i < num.length; i++) {
            num[i] = Integer.parseInt(JOptionPane.showInputDialog("digite o numero " + (1 + i)));

            if (escolha == num[i]) {
                System.out.println("tem o numero na posição : " + (1 + i));
                cheio = true;
            }
        }
        if (!cheio) {
            System.out.println(-1);
        }
        */
        //atividade 3//
        int tamanho = Integer.parseInt(JOptionPane.showInputDialog("Digite o tamanho da lista:"));
        int[] listaDeNumeros = new int[tamanho];

        for (int i = 0; i < listaDeNumeros.length; i++) {
            listaDeNumeros[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite o número da posição " + i + ":"));
        }

        int posicao = Integer.parseInt(JOptionPane.showInputDialog("Digite a posição que deseja remover:"));

        if (posicao < 0 || posicao >= listaDeNumeros.length) {
            JOptionPane.showMessageDialog(null, "Posição inválida!");
        } else {
            for (int i = posicao; i < listaDeNumeros.length - 1; i++) {
                listaDeNumeros[i] = listaDeNumeros[i + 1];
            }
            // Reduz o tamanho do array
            listaDeNumeros = Arrays.copyOf(listaDeNumeros, listaDeNumeros.length - 1);
        }

        JOptionPane.showMessageDialog(null, "Lista final: " + Arrays.toString(listaDeNumeros));

    }

}
