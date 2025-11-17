package Qt2;

// O adapter foi escolhido foi escolhido pois o padrao evita a necessidade de refazer as classes legadas,
//assim permitindo que um sistema seja integrado a outro antigo sem mudar o código original

public class Main {
    public static void main(String[] args) {
        SistemaBancarioLegado legado = new SistemaBancarioLegado();
        ProcessadorTransacoes processador = new Adapter(legado);

        RespostaTransacao resposta = processador.autorizar("1234 1234 1234 1234", 1500, "BRL");

        System.out.println("Aprovado: " + resposta.isAprovado());
        System.out.println("Mensagem: " + resposta.getMensagem());
    }
    
}
