package Qt2;

public class RespostaTransacao {

    private boolean aprovado;
    private String mensagem;

    public RespostaTransacao(boolean aprovado, String mensagem){
        this.aprovado = aprovado;
        this.mensagem = mensagem;
    }

    public boolean isAprovado(){
        return aprovado;
    }

    public String getMensagem(){
        return mensagem;
    }
    
}
