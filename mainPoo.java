package POO;

public class mainPoo {
    public static void main(String[] args) {
        pessoa pessoa1 = new pessoa();
        pessoa1.nome = "maria";
        pessoa1.falar();

        pessoa pessoa2 = new pessoa();
        pessoa2.nome = "joão";
        pessoa2.falar();

        monstro monstro1 = new monstro();
        monstro1.nome = "Shurek";
        monstro1.rugir();

        jogador jogador1 = new jogador();
        jogador1.nome= "pelé" ;
        jogador1.nivel = 2;
        jogador1.pontuacao = 3;
        jogador1.subirDeNivel();
        jogador jogador2 = new jogador();
        jogador2.nome = "maradona";
        jogador2.nivel = 3;
        jogador2.pontuacao = 5;
        jogador2.subirDeNivel();

        inimigo inimigo1 = new inimigo();
        inimigo1.forca = 70;
        inimigo1.nome = "burro";
        inimigo1.atacar();

        arma arma1 = new arma();
        arma1.nome = "bodoque";
        arma1.dano = 120;
        arma1.usar();

        inventario inventario1 = new inventario();
        inventario1.adicionarItem();
        inventario1.mostrarItens();

        personagem personagem1 = new personagem();
        personagem1.nome = " davi ";
        personagem1.vida = 1;
        personagem1.nivel = 100;
        personagem1.mostarStatus();

        usuario usuario1 = new usuario();
        usuario1.verificarSenha();

        jogo jogo1 = new jogo();
        jogo1.pontuacao = 25;
        jogo1.pontos = 10;
        jogo1.aumentarPontuacao();

        heroi heroi1 = new heroi();
        heroi1.nome = "Superman ";
        heroi1.classe = " Guerreiro";
        heroi1.metodoLutar();
    }
}
