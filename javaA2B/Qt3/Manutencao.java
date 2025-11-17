package Qt3;

public class Manutencao implements State{

    private UsinaNuclear usina;
    private State estadoAnt;

    public Manutencao(UsinaNuclear usina, State estadoAnt){
        this.usina = usina;
        this.estadoAnt = estadoAnt;
    }

    @Override
    public void verificarEstado(){
        System.out.println("Usina em manutencao");
    }

    @Override
    public void entrarManutencao(){
        System.out.println("Ja esta em manutencao");
    }

    @Override
    public void sairManutencao(){
        System.out.println("Saindo de manutencao e retornando ao estado anterior");
        usina.setState(estadoAnt);
    }
    
}
