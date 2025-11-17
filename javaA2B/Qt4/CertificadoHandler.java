package Qt4;

public class CertificadoHandler extends AbsValidador{
    
    @Override
    protected Resultado executarValidacao(DocumentoNFe doc) {

        if (!doc.certificadoValido) {
            return new Resultado(false, "Certificado expirado ou invalido");
        }

        return new Resultado(true, "Ok");
    }
}
