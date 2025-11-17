package Qt3;

public class AlertaAmarelo implements State{
    
    private UsinaNuclear usina;

    public AlertaAmarelo(UsinaNuclear usina){
        this.usina = usina;
    }

    @Override
    public void verificarEstado(){
        System.out.println("Alerta amarelo");

        if(usina.getTemperatura() > 400 && usina.tempoAlerta() > 30){
            System.out.println("Alerta vermelho");
            usina.setState(new AlertaVermelho(usina));
        }
    }

    @Override
    public void entrarManutencao(){
        System.out.println("Modo manutencao ativo");
        usina.setState(new Manutencao(usina, this));
    }

    @Override
    public void sairManutencao(){
        System.out.println("Retornando ao alerta amarelo");
    }
}
