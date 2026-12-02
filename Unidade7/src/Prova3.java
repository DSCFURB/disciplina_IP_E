
import java.util.Scanner;

public class Prova3 {

    private static Scanner tec = new Scanner(System.in);

    /**
     * Lê as encomendas distribuídas pelos veículos e armazena no vetor
     * @param distribuicao
     */
    public void lerDistribuicao(int[] distribuicao) {

        for (int i = 0; i < distribuicao.length; i++) {
            System.out.print("Encomendas distribuidas pelo veiculo " + i + ": ");
            distribuicao[i] = tec.nextInt();
        }

    }

    /**
     * Retorna os quatro menores veículos que distribuíram encomendas
     * @param distribuicao
     * @return
     */
    public String quatroMenores(int[] distribuicao) {
        //vetor de booleanos para indicar em que posições achou o menor valor
        boolean[] selecionados = new boolean[8];
        String resultado = "";

        //fazer quatro vezes pois precisa achar os quatro menores
        for (int i = 0; i < 4; i++) {
            int menor = Integer.MAX_VALUE;
            int posicao = -1;
            //percorrer o vetor de distribuição
            for (int j = 0; j < distribuicao.length; j++) {
                //verificar se o valor é o menor e se já não foi selecionado
                if (!selecionados[j] && distribuicao[j] < menor) {
                    menor = distribuicao[j];
                    posicao = j;
                }
            }
            //indicar qual valor foi selecionado como menor
            selecionados[posicao] = true;
            //concatenar no string
            if (i > 0) {
                resultado += " ";
            }

            resultado += posicao;
        }

        return resultado;
    }

    /**
     * calcula os totais distribuídos em cada rota
     * @param distribuicao
     * @return vetor das rotas
     */
    public int[] calcularRotas(int[] distribuicao) {
        //cria o vetor de rotas com 4 posições pois são 4 rotas
        int[] rotas = new int[4];

        //soma os valores vizinhos. Multiplica o índice por 2 pois a cada um que passa no vetor de rotas
        //precisa avançar dois no vetor de distribuição
        for (int i = 0; i < rotas.length; i++) {
            rotas[i] = distribuicao[i * 2] + distribuicao[i * 2 + 1];
        }

        return rotas;
    }

    /**
     * Encontra a rota com o menor número de encomendas entregues
     * @param rotas
     * @return índice da rota
     */
    public int rotaMenorDistribuicao(int[] rotas) {
        //considera que o menor número de encomdas foi na rota 0
        int menor = rotas[0];
        //guarda a posição da menor encomenda
        int posicao = 0;
        //percorre o vetor de rotas
        for (int i = 1; i < rotas.length; i++) {
            //verifica se o valor da rota é menor do que menor
            //fizemos isso pelo menos umas quatro vezes em aula
            if (rotas[i] <= menor) {
                menor = rotas[i];
                posicao = i;
            }
        }

        return posicao;
    }

    public static void main(String[] args) {

        Prova3 prova = new Prova3();

        int[] distribuicao = new int[8];

        prova.lerDistribuicao(distribuicao);

        String menores = prova.quatroMenores(distribuicao);

        int[] rotas = prova.calcularRotas(distribuicao);

        int menorRota = prova.rotaMenorDistribuicao(rotas);

        System.out.println("Quatro veiculos com menor distribuicao: " + menores);

        System.out.println("Quantidade de encomendas por rota:");

        for (int i = 0; i < rotas.length; i++) {
            System.out.println("Rota " + i + ": " + rotas[i]);
        }

        System.out.println("Rota com menor distribuicao: " + menorRota);
    }
}

