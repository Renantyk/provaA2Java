package Qt1;

public class StressTesting implements Risk{

    @Override
    public void calcularRisco(FinancialContext contexto) {
        System.out.println("Simulando cenarios com taxas: " + contexto.getTaxaJuros());
    }
    
}
