import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leitor = new Scanner(System.in);

        int player1 = Integer.MIN_VALUE;
        int player2 = Integer.MIN_VALUE;
        String escolhaJogador1;
        String escolhaJogador2;
        

        System.out.println("Vamos brincar de Pedra-Papel-Tesoura? ");
        System.out.println("Digite 1 para sim");
        System.out.println("Digite 2 para não");
        System.out.print("R: ");
        int jogar = leitor.nextInt();

        boolean jogaremos = iremosJogar(jogar);

        if(jogaremos){
            System.out.println("Ebaaaaa, Vamos Jogar!!!");
            System.out.println("");
            Thread.sleep(5000);
            limpaTela();
        }else{
            System.out.println("Tudo bem, então... Finalizando o jogo!");
            System.exit(0);
        }

        for(int i = 1; i <= 2; i++){;
            if(i == 1){
                System.out.println("jogador " + i + " sua vez");
                System.out.println("digite 1 para escolher pedra");
                System.out.println("digite 2 para escolher papel");
                System.out.println("digite 3 para escolher tesoura");
                System.out.print("R: ");
                player1 = leitor.nextInt();
                limpaTela();
                
            }else{
                System.out.println("jogador " + i + " sua vez");
                System.out.println("digite 1 para escolher pedra");
                System.out.println("digite 2 para escolher papel");
                System.out.println("digite 3 para escolher tesoura");
                System.out.print("R: ");
                player2 = leitor.nextInt();
                limpaTela();
            }
        }


        escolhaJogador1 = escolhaJogador(player1);
        escolhaJogador2 = escolhaJogador(player2);

        String verificandoVencedor = jokenpo(player1, player2);

        System.out.println("JO");
        Thread.sleep(2000);
        System.out.println("KEN");
        Thread.sleep(2000);
        System.out.println("PO");
        Thread.sleep(2000);

        System.out.println("O jogador 1 escolheu " + escolhaJogador1 + " e o jogador 2 escolheu " + escolhaJogador2);
        System.out.println("Portanto o vencedor é " + verificandoVencedor);

        leitor.close();
    }


    public static boolean iremosJogar(int jogar){
        if(jogar == 1){
            return true;
        }else{
            return false;
        }
    }

    //1 = pedra, 2 = papel, 3 tesoura
    public static String jokenpo(int jogador1, int jogador2){
        if(jogador1 == 1 && jogador2 == 1 || jogador1 == 2 && jogador2 == 2 || jogador1 == 3 && jogador2 ==3){
            return "empate";
        } else if(jogador1 == 1 && jogador2 == 3 || jogador1 == 2 && jogador2 == 1 || jogador1 == 3 && jogador2 == 2){
            return "jogador 1 venceu";
        } else {
            return "jogador 2 venceu";
        }
    }

    public static String escolhaJogador(int players){
        switch (players) {
            case 1:
                return "Pedra";

            case 2:
                return "Papel";
                    
            case 3:
                return "tesoura";
                        
            default:
                System.out.println("Escolha indisponível... Encerrando o jogo");
                System.exit(1);
                return "";
        }
    }

    public static void limpaTela() {
        try {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
