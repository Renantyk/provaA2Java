package Qt4;

public class SchemaXMLHandler extends AbsValidador{
    @Override
    protected Resultado executarValidacao(DocumentoNFe doc) {

        if (!doc.xml.contains("<NFe>")) {
            return new Resultado(false, "XML inválido contra o XSD.");
        }
        return new Resultado(true, "Ok");
    }
}
