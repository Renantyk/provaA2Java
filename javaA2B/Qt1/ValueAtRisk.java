package Qt1;

public class ValueAtRisk implements Risk{

    @Override
    public void calcularRisco(FinancialContext contexto) {
        System.out.println("Calculando risco com base no valor do portfolio: " + contexto.getValorPort() + " e volatilidade " + contexto.getVol());
    }
    
}
