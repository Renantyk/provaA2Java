package Qt4;

public class BancoDadosHandler extends AbsValidador{

    private boolean inseriu = false;

    @Override
    protected Resultado executarValidacao(DocumentoNFe doc) {

        if (doc.existeBD) {
            return new Resultado(false, "Ja existente");
        }

        inseriu = true;
        doc.existeBD = true;
        return new Resultado(true, "Inserido no bd");
    }

    @Override
    public void validar(DocumentoNFe doc) {
        boolean existiaAntes = doc.existeBD;

        super.validar(doc);

        if (!doc.enviadoSefaz && inseriu && !existiaAntes) {
            doc.existeBD = false;
            System.out.println("Rollback executado");
        }
    }
    
}
