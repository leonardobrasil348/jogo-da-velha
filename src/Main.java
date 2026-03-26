import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Character[][] tabuleiro = new Character[3][3];
        Scanner scan = new Scanner(System.in);

        int linhaUsuario;
        int colunaUsuario;

        // Monta o tabuleiro

        for (int linha = 0; linha < 3; linha++){
            for (int coluna = 0; coluna < 3; coluna++){
                tabuleiro[linha][coluna] = '_';
            }
        }

        while(true){

            //Loop para printar o tabuleiro
            for(int linha = 0; linha < 3; linha++){
                for (int coluna = 0; coluna < 3; coluna++ ){
                    System.out.printf("%3s", tabuleiro[linha][coluna]);
                }
                System.out.println();
            }

            //Loop para input do primeiro jogador
            while(true){
                System.out.println("Faça sua jogada inserindo a linha e coluna.");
                linhaUsuario = scan.nextInt() - 1;
                colunaUsuario = scan.nextInt() - 1;

                if(tabuleiro[linhaUsuario][colunaUsuario] == '_'){
                    tabuleiro[linhaUsuario][colunaUsuario] = 'X';
                    break;
                }
                System.out.println("Incorreto, preencha numa posição disponível.");

            }

            if(verificaVencedorJogador1(tabuleiro)){
                System.out.println("O jogador 1 VENCEU!");
                break;
            }

            // Printa o tabuleiro de novo
            for(int linha = 0; linha < 3; linha++){
                for (int coluna = 0; coluna < 3; coluna++ ){
                    System.out.printf("%3s", tabuleiro[linha][coluna]);
                }
                System.out.println();
            }

            //Loop para input do segundo jogador
            while(true){
                System.out.println("Faça sua jogada inserindo a linha e coluna.");
                linhaUsuario = scan.nextInt() - 1;
                colunaUsuario = scan.nextInt() - 1;

                if(tabuleiro[linhaUsuario][colunaUsuario] == '_'){
                    tabuleiro[linhaUsuario][colunaUsuario] = 'O';
                    break;
                }
                System.out.println("Incorreto, preencha numa posição disponível.");
            }

            if(verificaVencedorJogador2(tabuleiro)){
                System.out.println("O jogador 2 VENCEU!");
                break;
            }
        }
    }

    public static boolean verificaVencedorJogador1(Character[][] tabuleiro){
        // Verifica se a sequência é vertical
        if(tabuleiro[0][0] == 'X' && tabuleiro[1][0] == 'X' && tabuleiro[2][0] == 'X'){
            return true;
        }
        else if (tabuleiro[0][1] == 'X' && tabuleiro[1][1] == 'X' && tabuleiro[2][1] == 'X'){
            return true;
        }
        else if (tabuleiro[0][2] == 'X' && tabuleiro[1][2] == 'X' && tabuleiro[2][2] == 'X'){
            return true;
        }

        // Verifica se a sequência é horinzontal
        if (tabuleiro[0][0] == 'X' && tabuleiro[0][1] == 'X' && tabuleiro[0][2] == 'X'){
            return true;
        }
        else if (tabuleiro[1][0] == 'X' && tabuleiro[1][1] == 'X' && tabuleiro[1][2] == 'X'){
            return true;
        }
        else if (tabuleiro[2][0] == 'X' && tabuleiro[2][1] == 'X' && tabuleiro[2][2] == 'X'){
            return true;
        }

        // Verifica se a sequência é na diagonal

        if (tabuleiro[0][0] == 'X' && tabuleiro[1][1] == 'X' && tabuleiro[2][2] == 'X'){
            return true;
        }
        else if (tabuleiro[0][2] == 'X' && tabuleiro[1][1] == 'X' && tabuleiro[2][0] == 'X'){
            return true;
        }

        return false;
    }

    public static boolean verificaVencedorJogador2(Character[][] tabuleiro){
        // Verifica se a sequência é vertical
        if(tabuleiro[0][0] == 'O' && tabuleiro[1][0] == 'O' && tabuleiro[2][0] == 'O'){
            return true;
        }
        else if (tabuleiro[0][1] == 'O' && tabuleiro[1][1] == 'O' && tabuleiro[2][1] == 'O'){
            return true;
        }
        else if (tabuleiro[0][2] == 'O' && tabuleiro[1][2] == 'O' && tabuleiro[2][2] == 'O'){
            return true;
        }

        // Verifica se a sequência é horinzontal
        if (tabuleiro[0][0] == 'O' && tabuleiro[0][1] == 'O' && tabuleiro[0][2] == 'O'){
            return true;
        }
        else if (tabuleiro[1][0] == 'O' && tabuleiro[1][1] == 'O' && tabuleiro[1][2] == 'O'){
            return true;
        }
        else if (tabuleiro[2][0] == 'O' && tabuleiro[2][1] == 'O' && tabuleiro[2][2] == 'O'){
            return true;
        }

        // Verifica se a sequência é na diagonal

        if (tabuleiro[0][0] == 'O' && tabuleiro[1][1] == 'O' && tabuleiro[2][2] == 'O'){
            return true;
        }
        else if (tabuleiro[0][2] == 'O' && tabuleiro[1][1] == 'O' && tabuleiro[2][0] == 'O'){
            return true;
        }

        return false;
    }
}