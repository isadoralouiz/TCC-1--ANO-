import java.util.Scanner;

public class Perguntados_2 {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {

        String nomeJogadores = null;
        nomeJogadores = lerNomeJogadores();

        imprimirInformacoesImportantes();

        char temas = ' ';
        System.out.println("Digite 'H' para ser direcionado ao tema");
        temas = lerTemas();

        // VETORES COM AS PERGUNTAS
        String[] historia = {
                "H1 - A primeira capital do Brasil foi: 1) São Paulo  2) Salvador 3) Rio de Janeiro 4) Brasília",
                "H2 - No período pré-colonial a atividade econômica que teve maior destaque foi:  1) Agricultura  2) Pecuária 3) Mineração 4) Extração do pau-brasil",
                "H3 - Quem assinou a lei Áurea no Brasil?  1) Dom Pedro II  2) Princesa Isabel 3) Getúlio Vargas 4) Juscelino Kubitschek",
                "H4 - Quem foi o primeiro Presidente do Brasil?  1) Juscelino Kubitschek 2) Getúlio Vargas 3) Deodoro da Fonseca 4) Marechal Castelo Branco" };

        String[] portugues = {
                "P1 - Nome do símbolo * é: 1) Asterisco 2) Parêntese 3) Colchete 4)Chave",
                "P2 - O antônimo de agitado é: 1) Nervoso 2) Ansioso 3) Tranquilo 4) Apressado",
                "P3 - Qual é a figura de linguagem presente na expressão 'calcanhar de Aquiles'? 1) Metáfora 2) Hipérbole 3) Metonímia 4) Alusão",
                "P4 - Sorrateiro é o mesmo que: 1) Astuto 2) Assustado 3) Covarde 4) Furtivo" };

        String[] filosofia = {
                "F1 - Nunca use transporte público. Eles sempre atrasam:  1) Dicto Simpliciter 2) Hipótese Contrária ao Fato 3) Post Hoc  4) Premissas Contraditórias",
                "F2 - Lavei o carro hoje e, em seguida, começou a chover. Claramente, lavar o carro trouxe a chuva: 1) Dicto Simpliciter 2) Post Hoc 3) Hipótese Contrária ao Fato 4) Premissas Contraditórias",
                "F3 - Um cão me mordeu uma vez. Todos os cães são perigosos: 1) Generalização Apressada 2) Post Hoc 3) Dicto Simpliciter 4) Premissas Contraditórias",
                "F4 - Se não tivéssemos pintado a casa de azul, o tempo não teria melhorado. A pintura da casa trouxe o bom clima: 1) Dicto Simpliciter 2) Post Hoc 3) Generalização Apressada 4) Hipótise Contrária ao Fato" };

        String[] matematica = {
                "M1 - Ganhei 100 balas. Dei 20 para Gabi e 10 para Bela. Com quantas balas fiquei? 1) 70     2) 56     3) 80     4) 64",
                "M2 - Maurício tinha 8 caixas com 7 cadernos cada uma. Ele ganhou mais 6 cadernos. Quantos cadernos ele tem agora? 1) 54     2) 62      3) 70      4) 78",
                "M3 - Junior comeu 25% do total de balas. Sabendo que ele tinha 36 balas, quantas balas ainda lhe restam? 1) 9     2) 18     3) 27     4) 32",
                "M4 - Sabendo que A = 5 e B = 2 e C = -2, calcule o valor de: -2a + 32B - 2C? 1) 60     2) 58     3) 56     4) 54" };

        String[] geografia = {
                "G1 - Qual a capital do México? 1) Cancún     2) Guadalajara     3) Cidade do México     4) Monterrey",
                "G2 - O país El Salvador está localizado na: 1) América do Sul     2) América do Norte     3) América Central    4) Europa",
                "G3 - Em que continente está localizado o Catar? 1) Ásia      2) Europa     3)África     4) Oceania",
                "G4 - Geologia é a ciência que estuda? 1) Os seres vivos     2) O clima     3)O espaço      4) Crosta Terrestre" };

        int[] respUsuarioHistoria = new int[historia.length];
        int[] respUsuarioPortgues = new int[portugues.length];
        int[] respUsuarioFilosofia = new int[filosofia.length];
        int[] respUsuarioMatematica = new int[matematica.length];
        int[] respUsuarioGeografia = new int[geografia.length];

        final int quebraFOR = 1;

        System.out.println(
                "                                           ******************* QUESTÕES ********************");
        System.out.println("obs: responda confome as instruçẽos :)");
        System.out.println();

        for (int i = 0; i < quebraFOR; i++) {

            if (temas == 'H') {
                for (int j = 0; j < historia.length; j++) {
                    System.out.println();
                    System.out.println(historia[j]);

                }
                respUsuarioHistoria = lerRespostasUsuario(respUsuarioHistoria);

            }

            System.out.println();
            System.out.println("Digite 'P' para ser direcionado ao próximo tema: ");
            temas = lerTemas();

            if (temas == 'P') {
                for (int j = 0; j < portugues.length; j++) {
                    System.out.println();
                    System.out.println(portugues[j]);

                }
                respUsuarioPortgues = lerRespostasUsuario(respUsuarioPortgues);

            }

            System.out.println();
            System.out.println("Digite 'F' para ser direcionado ao próximo tema: ");
            temas = lerTemas();

            if (temas == 'F') {
                for (int j = 0; j < filosofia.length; j++) {
                    System.out.println();
                    System.out.println(filosofia[j]);

                }
                respUsuarioFilosofia = lerRespostasUsuario(respUsuarioFilosofia);

            }

            System.out.println();
            System.out.println("Digite 'M' para ser direcionado ao próximo tema: ");
            temas = lerTemas();

            if (temas == 'M') {
                for (int j = 0; j < matematica.length; j++) {
                    System.out.println();
                    System.out.println(matematica[j]);

                }
                respUsuarioMatematica = lerRespostasUsuario(respUsuarioMatematica);
            }

            System.out.println();
            System.out.println("Digite 'G' para ser direcionado ao próximo tema: ");
            temas = lerTemas();

            if (temas == 'G') {
                for (int j = 0; j < geografia.length; j++) {
                    System.out.println();
                    System.out.println(geografia[j]);

                }
                respUsuarioGeografia = lerRespostasUsuario(respUsuarioGeografia);

            }

        }

        int[] respostasCorretasHist = { 2, 4, 2, 3 };
        int[] respostasCorretasPort = { 1, 3, 4, 4 };
        int[] respostasCorretasFilo = { 1, 2, 1, 4 };
        int[] respostasCorretasMat = { 1, 2, 1, 2 };
        int[] respostasCorretasGeo = { 3, 3, 1, 4 };

        System.out.println();
        System.out.println(
                "                                                         +++++++++++++++ CORREÇÕES ++++++++++++++");
        System.out.println();
        System.out.println("                        ************** Correção História **************");
        imprimirCorrecao(respUsuarioHistoria, respostasCorretasHist);

        System.out.println("                        ************** Correção Português **************");
        imprimirCorrecao(respUsuarioPortgues, respostasCorretasPort);

        System.out.println("                        ************** Correção Filosofia **************");
        imprimirCorrecao(respUsuarioFilosofia, respostasCorretasFilo);

        System.out.println("                        ************** Correção Matemática **************");
        imprimirCorrecao(respUsuarioMatematica, respostasCorretasMat);

        System.out.println("                        ************** Correção Geografia **************");
        imprimirCorrecao(respUsuarioGeografia, respostasCorretasGeo);

        System.out.println();
        System.out.println(
                "                                                         ++++++++++++++ PONTUAÇÕES +++++++++++++++");
        System.out.println();
        System.out.println();
        int pontuacaoHist = 0;
        System.out.println("-------------------- PONTUAÇÃO HISTÓRIA -------------------------");
        pontuacaoHist = verificarPontuacao(respUsuarioHistoria, respostasCorretasHist);

        int pontuacaoPort = 0;
        System.out.println("-------------------- PONTUAÇÃO PORTUGUÊS -------------------------");
        pontuacaoPort = verificarPontuacao(respUsuarioPortgues, respostasCorretasPort);

        int pontuacaoFilo = 0;
        System.out.println("-------------------- PONTUAÇÃO FILOSOFIA -------------------------");
        pontuacaoFilo = verificarPontuacao(respUsuarioFilosofia, respostasCorretasFilo);

        int pontuacaoMat = 0;
        System.out.println("-------------------- PONTUAÇÃO MATEMÁTICA -------------------------");
        pontuacaoMat = verificarPontuacao(respUsuarioMatematica, respostasCorretasMat);

        int pontuacaoGeo = 0;
        System.out.println("-------------------- PONTUAÇÃO GEOGRAFIA -------------------------");
        pontuacaoGeo = verificarPontuacao(respUsuarioGeografia, respostasCorretasGeo);

        int pontosGeral = 0;
        System.out.println("-------------------- PONTUAÇÃO GERAL ------------------------");
        pontosGeral = classificarPontuacaoGERAL(pontuacaoHist, pontuacaoPort, pontuacaoFilo, pontuacaoMat, pontuacaoGeo,
                nomeJogadores);

        imprimirRanking(nomeJogadores, pontosGeral);

    }

    public static int classificarPontuacaoGERAL(int pontuacaoHist, int pontuacaoPort, int pontuacaoFilo,
            int pontuacaoMat, int pontuacaoGeo, String nomeJogadores) {

        int pontosGeral = 0;

        pontosGeral = pontuacaoHist + pontuacaoGeo + pontuacaoMat + pontuacaoPort + pontuacaoFilo;

        System.out.println(pontosGeral);
        System.out.println();

        return pontosGeral;
    }

    public static void imprimirCorrecao(int[] respostasUsuario, int[] respostasCorretas) {

        System.out.println();
        System.out.println(
                "SE VOCÊ ACERTOU A QUESTÃO, RECEBERÁ UMA MENSAGEM 'ACERTOU', SE ERROU RECEBERÁ A MENSAGEM 'error 404'");
        System.out.println(" **** As respostas corrigidas estão na ordem que o jogador respondeu **** ");
        System.out.println();

        for (int i = 0; i < respostasCorretas.length; i++) {

            if (respostasUsuario[i] == respostasCorretas[i]) {
                System.out.println("ACERTOU!!!!!");
            } else {
                System.out.println("error 404, a alternativa correta é: " + respostasCorretas[i]);
            }
        }
        System.out.println();
    }

    public static int verificarPontuacao(int[] respostasUsuario, int[] respostasCorretas) {

        int pontuacao = 0;

        for (int i = 0; i < respostasUsuario.length; i++) {

            if (respostasUsuario[i] == respostasCorretas[i]) {
                pontuacao++;
            }

        }
        System.out.println(pontuacao);

        return pontuacao;
    }

    public static int lerJogadores() {
        int jogadores = 0;

        System.out.println("Digite a quantidade de Jogadores: ");
        jogadores = LER.nextInt();
        return jogadores;
    }

    public static int[] lerRespostasUsuario(int[] respostasUsuario) {

        System.out.println();
        for (int i = 0; i < respostasUsuario.length; i++) {

            do {
                int numQuest = i + 1;
                System.out.println("****** Resposta Da Questão " + numQuest
                        + " (apenas o número da alternativa que julgar correta): ");

                respostasUsuario[i] = LER.nextInt();

            } while (respostasUsuario[i] < 1 || respostasUsuario[i] > 4);

        }
        return respostasUsuario;
    }

    public static char lerTemas() {
        char temas = ' ';

        do {

            temas = LER.next().charAt(0);

        } while (temas == 'h' || temas == 'f' || temas == 'm' || temas == 'g' || temas == 'p' || Character.isDigit(temas));
        return temas;
    }

    public static String lerNomeJogadores() {

        String nomeJogadores = null;
        System.out.println("Nome do jogador: ");
        nomeJogadores = LER.nextLine();

        return nomeJogadores;
    }

    public static void imprimirInformacoesImportantes() {
        System.out.println();
        System.out.println();
        System.out.println("************** INFORMAÇÕES IMPORTANTES **************");
        System.out.println("H = História");
        System.out.println("P = Português");
        System.out.println("F = Filosofia");
        System.out.println("M = Matemática");
        System.out.println("G = Geografia");
        System.out.println();
        System.out.println(
                " ** Os números ao lado das letras são os níveis de cada qustão. Ex: M1 = Matemática do nível 1");
        System.out.println();
        System.out.println();

    }

    public static void imprimirRanking(String nomeJogadores, int pontosGeral) {

        System.out.println();
        System.out.println("................................ RANKING DO JOGADOR(A) " + nomeJogadores
                + "...................................");
        System.out.println();
        System.out.println("O jogador(a) " + nomeJogadores + " obteve " + pontosGeral + " pontos!!!!");
        System.out.println();
        System.out.println();
        System.out.println("                   ******************** PARABENS!!! ********************");
        System.out.println(
                "                                                                                                                      fim.");

    }
}
