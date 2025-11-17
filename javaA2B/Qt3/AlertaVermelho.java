package Qt3;

public class AlertaVermelho implements State{

    private UsinaNuclear usina;

    public AlertaVermelho(UsinaNuclear usina){
        this.usina = usina;
    }

    @Override
    public void verificarEstado(){
        System.out.println("Alerta vermelho");

        if(!usina.resfriamento()){
            System.out.println("Entrando em emergencia");
            usina.setState(new Emergencia(usina));
        }
    }

    @Override
    public void entrarManutencao(){
        System.out.println("Modo manutencao ativo");
        usina.setState(new Manutencao(usina, this));
    }

    @Override
    public void sairManutencao(){
        System.out.println("Voltando ao alerta vermelho");
    }
    
}
