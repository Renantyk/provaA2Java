package Qt1;

// O padrao Strategy foi escolhido para encapsular cada algoritmo de risco em sua própria classe, assim
// permitindo que o sistema resolva o problema que o algoritmo seja intercambiavel em tempo de execução.

public class Main {
    public static void main(String[] args) {
        FinancialContext contexto =  new FinancialContext(1000, 0.15, 0.05);
        RiskAnalyzer analisador = new RiskAnalyzer();

        analisador.setStrategy(new ValueAtRisk());
        analisador.execAnalise(contexto);

        analisador.setStrategy(new ExpectedShortfall());
        analisador.execAnalise(contexto);

        analisador.setStrategy(new StressTesting());
        analisador.execAnalise(contexto);
    }
    
}
