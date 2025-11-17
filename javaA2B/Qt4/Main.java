package Qt4;

public class Main {

    public static void main(String[] args) {
        DocumentoNFe doc = new DocumentoNFe("<NFe></NFe>");
        doc.certificadoValido = true;

        AbsValidador v1 = new SchemaXMLHandler();
        AbsValidador v2 = new CertificadoHandler();
        AbsValidador v3 = new RegrasFiscaisHandler();
        AbsValidador v4 = new BancoDadosHandler();
        AbsValidador v5 = new SefazHandler();

        v1.setNext(v2);
        v2.setNext(v3);
        v3.setNext(v4);
        v4.setNext(v5);

        v1.validar(doc);
    }
    
}
