package POO;

import javax.swing.*;

public class usuario {
    String nome;
    String senha = JOptionPane.showInputDialog("qual a senha ? ");
    String senhaDigitada;
    public void verificarSenha(){

        if(senhaDigitada == senha) {
            System.out.println(" a senha digitada é a correta");
        }else{
            System.out.println(" a senha digitada não é a correta");
        }

    }
}
