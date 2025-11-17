package Qt4;

public class SefazHandler extends AbsValidador{

     @Override
    protected Resultado executarValidacao(DocumentoNFe doc) {

        if (!doc.impostosOK) {
            return new Resultado(false, "Regras fiscais falharam");
        }

        if (Math.random() > 0.7) {
            return new Resultado(false, "Falha");
        }

        doc.enviadoSefaz = true;

        return new Resultado(true, "Enviada com sucesso");
    }
    
}
