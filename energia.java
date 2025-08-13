package POO;

public class energia {
        boolean acesa;

        public void metodoLigar() {
            acesa = true;
            System.out.println("a lampada foi acessa");
        }

        public void metodoDesligar() {
            acesa = false;
            System.out.println("a lampada foi desligada");
        }
}