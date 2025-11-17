package Qt1;

public class FinancialContext {
    private double valorPort;
    private double vol;
    private double taxaJuros;

    public FinancialContext(double valorPort, double vol, double taxaJuros){
        this.valorPort = valorPort;
        this.vol = vol;
        this.taxaJuros = taxaJuros;
    }

    public double getValorPort(){
        return valorPort;
    }

    public double getVol(){
        return vol;
    }

    public double getTaxaJuros(){
        return taxaJuros;
    }
}
