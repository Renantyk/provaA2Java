package Qt4;

public class RegrasFiscaisHandler extends AbsValidador{
    @Override
    protected Resultado executarValidacao(DocumentoNFe doc) {

        if (!doc.certificadoValido) {
            return new Resultado(false, "Certificado invalido");
        }
        doc.impostosOK = true;

        return new Resultado(true, "Ok");
    }
    
}
