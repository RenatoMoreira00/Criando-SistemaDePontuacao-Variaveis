public class SistemaDePontuacao {
    public static void main(String[] args) {
        int Pontos = 75;

        boolean pontuacaoPlatina = Pontos >= 80;
        boolean pontuacaoOuro = Pontos >= 75;
        boolean pontuacaoPrata = Pontos >= 60;
        boolean pontuacaoBronze = Pontos >= 50;

        if (pontuacaoPlatina) {
            System.out.println("Platina");
        } else if (pontuacaoOuro) {
            System.out.println("Ouro");
        } else if (pontuacaoPrata) {
            System.out.println("Prata");
        } else if (pontuacaoBronze) {
            System.out.println("Bronze");
        } else {
            System.out.println("Sem pontuação");
        }
    }
}