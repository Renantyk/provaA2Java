package Qt3;

public class Emergencia implements State{

    private UsinaNuclear usina;

    public Emergencia(UsinaNuclear usina){
        this.usina = usina;
    }

    @Override
    public void verificarEstado(){
        System.out.println("Emergencia ligada");
    }

    @Override
    public void entrarManutencao(){
        System.out.println("Nao é possivel entrar em manutencao");
    }

    @Override
    public void sairManutencao(){
        System.out.println("Nao esta em manutencao");
    }
    
}
