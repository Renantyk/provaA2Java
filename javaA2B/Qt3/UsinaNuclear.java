package Qt3;

public class UsinaNuclear {

    private State state;
    private int temperatura;
    private boolean resfriamentoFun = true;
    private int tempoAlerta = 0;

    public UsinaNuclear(){
        this.state = new Desligada(this);
    }

    public void setState(State state){
        this.state = state;
    }

    public void atualizar() {
        state.verificarEstado();
    }

    public void entrarManutencao() {
        state.entrarManutencao();
    }

    public void sairManutencao() {
        state.sairManutencao();
    }
    
    public int getTemperatura(){
        return temperatura;
    }

    public void setTemperatura(int t){
        this.temperatura = t;
    }

    public boolean resfriamento(){
        return resfriamentoFun;
    }

    public void setResfriamento(boolean ok){
        this.resfriamentoFun = ok;
    }

    public void aumentarAlerta(){
        tempoAlerta++;
    }

    public int tempoAlerta(){
        return tempoAlerta;
    }
}
