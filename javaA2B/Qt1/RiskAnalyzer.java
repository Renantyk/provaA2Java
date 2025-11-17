package Qt1;

public class RiskAnalyzer {

    private Risk risk;

    public void setStrategy(Risk risk){
        this.risk = risk;
    }

    public void execAnalise(FinancialContext contexto){
        
        if(risk == null){
            System.out.println("Nenhuma estrategia definida");
        }else{
            risk.calcularRisco(contexto);
        }
    }
    
}
