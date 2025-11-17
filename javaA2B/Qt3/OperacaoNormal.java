package Qt3;

public class OperacaoNormal implements State{
    
    private UsinaNuclear usina;

    public OperacaoNormal(UsinaNuclear usina){
        this.usina = usina;
    }

    @Override
    public void verificarEstado(){
        System.out.println("Usina em operaçao normal");

        if(usina.getTemperatura() > 300){
            System.out.println("Usina acima de 300, indo para o alerta amarelo");
            usina.setState(new AlertaAmarelo(usina));
        }
    }

    @Override
    public void entrarManutencao(){
        System.out.println("Modo manutencao ativado");
        usina.setState(new Manutencao(usina, this));
    }

    @Override
    public void sairManutencao(){
        System.out.println("Usina ja esta em operacao");
    }
}
