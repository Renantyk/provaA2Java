package Qt3;

public class Desligada implements State{

    private UsinaNuclear usina;

    public Desligada(UsinaNuclear usina){
        this.usina = usina;
    }

    @Override
    public void verificarEstado(){
        System.out.println("Usina desligada");

        if(usina.getTemperatura() > 50){
            System.out.println("Nao foi possivel ligar");
        } else{
            System.out.println("Ligando usina");
            usina.setState(new OperacaoNormal(usina));
        }
    }

    @Override
    public void entrarManutencao(){
        System.out.println("Entrnado em manutencao");
        usina.setState(new Manutencao(usina, this));
    }

    @Override
    public void sairManutencao(){
        System.out.println("Usina ja desligada");
    }

    
}
