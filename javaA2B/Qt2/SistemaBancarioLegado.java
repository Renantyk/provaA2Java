package Qt2;

import java.util.HashMap;

public class SistemaBancarioLegado {

    // Retorna mapa com resposta
    public HashMap<String, Object> processarTransacao(HashMap<String, Object> parametros) {

        double valor = (double) parametros.get("valor");

        boolean aprovado = valor <= 1000;

        HashMap<String, Object> resposta = new HashMap<>();

        if (aprovado) {
            resposta.put("status", "OK");
            resposta.put("codigo", 0);
            resposta.put("mensagem", "Transacao aprovada (legado)");
        } else {
            resposta.put("status", "FALHA");
            resposta.put("codigo", 99);
            resposta.put("mensagem", "Valor excede limite (legado)");
        }

        return resposta;
    }
}

