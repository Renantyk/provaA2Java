package Qt2;

import java.util.HashMap;

public class Adapter implements ProcessadorTransacoes{

    private SistemaBancarioLegado legado;
    
    public Adapter(SistemaBancarioLegado legado){
        this.legado = legado;
    }

    @Override
    public RespostaTransacao autorizar(String cartao, double valor, String moeda) {
        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put("cartao", cartao);
        parametros.put("valor", valor);
        parametros.put("moeda", mapearMoeda(moeda));

        parametros.put("canal", "teste");

        HashMap<String, Object> respostaLegado = legado.processarTransacao(parametros);

        return converterResposta(respostaLegado);
    }

    private RespostaTransacao converterResposta(HashMap<String, Object> resposta) {
        boolean aprovado = "OK".equals(resposta.get("status"));
        String mensagem = (String) resposta.get("mensagem");

        return new RespostaTransacao(aprovado, mensagem);
    }

     private int mapearMoeda(String moeda) {
        int codigo;

        switch (moeda){
            case "USD":
                codigo = 1;
                break;
            case "EUR":
                codigo = 2;
                break;
            case "BRL":
                codigo = 3;
                break;
            default:
                throw new IllegalArgumentException("Moeda nao suportada");
        }
        return codigo;
    }
    
}
