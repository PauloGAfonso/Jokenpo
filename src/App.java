import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Vamos brincar de Pedra-Papel-Tesoura? ");
        System.out.println("Digite 1 para sim");
        System.out.println("Digite 2 para não");
        System.out.print("R: ");
        int jogar = leitor.nextInt();

        boolean jogaremos = iremosJogar(jogar);

        if(jogaremos){
            System.out.println("Ebaaaaa, Vamos Jogar!!!");
            System.out.println("");
        }else{
            System.out.println("Tudo bem, então... Finalizando o jogo!");
            System.exit(0);
        }



        leitor.close();
    }


    public static boolean iremosJogar(int jogar){
        if(jogar == 1){
            return true;
        }else{
            return false;
        }
    }


    

}
