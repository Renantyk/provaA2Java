package Qt4;

public abstract class AbsValidador {

    protected AbsValidador next;
    protected static int falhas = 0;

    public void setNext(AbsValidador next){
        this.next = next;
    }

    public void validar(DocumentoNFe doc){

        if (falhas >= 3) {
            System.out.println("CIRCUIT BREAKER ATIVADO! Cadeia encerrada.");
            return;
        }

        final Resultado[] resultado = new Resultado[1];

        Thread t = new Thread(() -> {
            resultado[0] = executarValidacao(doc);
        });

        t.start();

        try {
            t.join(3000);

            if (t.isAlive()) {
                    t.interrupt();
                    falhas++;
                    System.out.println("Timeout: validador demorou demais.");
                    return;
            }

        } catch (Exception e) {
            falhas++;
            System.out.println("Erro: " + e.getMessage());
            return;
        }
        System.out.println(resultado[0].msg);

        if (!resultado[0].sucesso) {
            falhas++;
            return;
        }

        if (next != null) {
            next.validar(doc);
        }
    }

    protected abstract Resultado executarValidacao(DocumentoNFe doc);
}
