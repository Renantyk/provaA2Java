package Qt3;

// Aqui o state foi utilizado pois ajuda a evitar varios ifs, permite adicionar novos estados sem quebrar o sistema, e cada estado encapsula suas regras.

public class Main {

    public static void main(String[] args) {
        
        UsinaNuclear usina = new UsinaNuclear();

        usina.atualizar();

        usina.setTemperatura(350);
        usina.atualizar();

        usina.aumentarAlerta();
        usina.setTemperatura(450);
        usina.aumentarAlerta();
        usina.aumentarAlerta();
        usina.atualizar();

        usina.setResfriamento(false);
        usina.atualizar();
    }
    
}
