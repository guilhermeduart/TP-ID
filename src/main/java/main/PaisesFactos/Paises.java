
package main.PaisesFactos;

import java.util.ArrayList;
import java.util.List;

import org.jdom2.Document;
import org.jdom2.Element;
import main.Validacoes.htmlWrappers;
import main.Validacoes.xmlFile;

/**
 *
 * @author guizi
 */
public class Paises {
    private final String paises;
    private final String iso;
    private final String nome;

    private final String nomePresidente;

    private final String linkBandeira;
    private final String hino;


    //private final String query;

    public Paises(String paises, String iso, String nome, String nomePresidente, String linkBandeira, String hino) {
        //this.query = query;
        this.paises = paises;
        this.iso = iso;
        this.nome = nome;
        this.nomePresidente = nomePresidente;
        this.linkBandeira = linkBandeira;
        this.hino = hino;

    }



    /*public String getQuery(){
        return query;
    }*/
    public String getPaises(){
        return paises;
    }

    public String getIso() {
        return iso;
    }

    public String getNome() {
        return nome;
    }

    public String getNomePresidente() {
        return nomePresidente;
    }

    public String getLinkBandeira() {
        return linkBandeira;
    }
    public String getHino(){
        return hino;
    }





    public Element getPaisesElement() {
        Element raiz = new Element("pais");
        raiz.setAttribute("iso", this.iso);
        raiz.addContent(new Element("nome").addContent(this.nome));
        raiz.addContent(new Element("presidente").addContent(this.nomePresidente));
        raiz.addContent(new Element("bandeira").addContent(this.linkBandeira));
        raiz.addContent(new Element("hino").addContent(this.hino));

        return raiz;
    }

    public static Paises getPaises(String nome) {
        Document paises = xmlFile.readXMLFile("paises.xml");
        if(paises != null) {
            for (Element pais : paises.getRootElement().getChildren()) {
                if(pais.getChild("nome").getValue().equalsIgnoreCase(nome)) {
                    return getPaisesFromElement(pais);
                }
            }
        }

        // Se o país não estiver no arquivo XML, obtém do web service
        Paises pais = htmlWrappers.getPaisesFromWeb(nome);

        // Adiciona o país ao arquivo XML
        if (paises == null) {
            paises = new Document();
            Element coll = new Element("paises");
            paises.setRootElement(coll);
        }
        paises.getRootElement().addContent(pais.getPaisesElement());
        xmlFile.writeToFile(paises, "paises.xml");

        return pais;
    }

    private static Paises getPaisesFromElement(Element element) {
        return new Paises(
                //element.getAttributeValue("query"),
                //element.getChild("paises").getValue(),
                "",
                element.getAttributeValue("iso"),
                element.getChild("nome").getValue(),
                element.getChild("presidente").getValue(),
                element.getChild("bandeira").getValue(),
                element.getChild("hino").getValue()
        );
    }

    public void deletePaisFromFile() {
        Document paisDocumento = xmlFile.readXMLFile("paises.xml");
        if(paisDocumento != null) {
            List<Element> contentList = new ArrayList<>(paisDocumento.getRootElement().getChildren());
            for (Element pais : contentList) {
                if(pais.getChild("nome").getValue().equalsIgnoreCase(nome)) {
                    paisDocumento.getRootElement().removeContent(pais);
                    xmlFile.writeToFile(paisDocumento, "paises.xml");
                    break;
                }
            }
            Factos.deleteFactosFromFile(this.iso);
        }
    }

}