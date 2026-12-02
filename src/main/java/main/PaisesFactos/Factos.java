/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.PaisesFactos;

import org.jdom2.Document;
import org.jdom2.Element;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import main.Validacoes.xmlFile;
import main.Validacoes.htmlWrappers;

/**
 *
 * @author guizi
 */
public class Factos {

    private String iso;
    private String nome;
    private String capital;
    private String moeda;
    private String populacao;
    private String area;
    private String crescimentoPopulacao;
    private String cidadesFamosas;
    private String dominio;
    private String idiomasOf;



    public Factos(String iso, String nome, String capital, String moeda, String populacao, String area, String crescimentoPopulacao, String cidadesFamosas, String dominio, String idiomasOf) {
        this.iso = iso;
        this.nome = nome;
        this.capital = capital;
        this.moeda = moeda;
        this.populacao = populacao;
        this.area = area;
        this.crescimentoPopulacao = crescimentoPopulacao;
        this.cidadesFamosas = cidadesFamosas;
        this.dominio = dominio;
        this.idiomasOf = idiomasOf;

    }


    public String getIso() {
        return iso;
    }

    public String getNome() {
        return nome;
    }

    public String getCapital() {
        return capital;
    }

    public String getMoeda() {
        return moeda;
    }

    public String getPopulacao() {
        return populacao;
    }

    public String getArea() {
        return area;
    }

    public String getCrescimentoPopulacao() {
        return crescimentoPopulacao;
    }

    public String getCidadesPopulosas() {
        return cidadesFamosas;
    }

    public String getDominio() {
        return dominio;
    }

    public String getIdiomasOf() {
        return idiomasOf;
    }


    public Element getFactosElement() {
        Element raiz = new Element("pais");
        raiz.setAttribute("iso", this.iso);
        //raiz.setAttribute("query", this.query);
        raiz.addContent(new Element("nome").addContent(this.nome));
        raiz.addContent(new Element("capital").addContent(this.capital));
        raiz.addContent(new Element("area").addContent(this.area));
        raiz.addContent(new Element("moeda").addContent(this.moeda));
        raiz.addContent(new Element("populacao").addContent(this.populacao));
        raiz.addContent(new Element("dominio").addContent(this.dominio));
        raiz.addContent(new Element("crescimentoPopulacao").addContent(this.crescimentoPopulacao));
        raiz.addContent(new Element("cidadesFamosas").addContent(this.cidadesFamosas));
        raiz.addContent(new Element("idiomasOf").addContent(this.idiomasOf));

        return raiz;
    }

    public static Factos getFactosFromPais(Paises pais) {
        if(pais == null) return null;

        Document facDoc = xmlFile.readXMLFile("factos.xml");
        if(facDoc == null) {
            facDoc = new Document();
            Element coll = new Element("lista");

            Factos factos = htmlWrappers.getFactosFromWeb(pais.getNome());
            if(factos == null) return null;
            factos.iso = pais.getIso();

            coll.addContent(factos.getFactosElement());
            facDoc.setRootElement(coll);
            xmlFile.writeXMLToFileValid(facDoc, "factos");
            return factos;
        } else {
            for (Element factos : facDoc.getRootElement().getChildren()) {
                if(factos.getAttribute("iso").getValue().equalsIgnoreCase(pais.getIso())) {
                    return getFactosFromElement(factos);
                }
            }
            Factos factos = htmlWrappers.getFactosFromWeb(pais.getNome());
            facDoc.getRootElement().addContent(factos.getFactosElement());
            xmlFile.writeXMLToFileValid(facDoc, "factos");
            return factos;
        }
    }

    private static Factos getFactosFromElement(Element element) {
        return new Factos(
                element.getAttributeValue("iso"),
                element.getChild("nome").getValue(),
                element.getChild("capital").getValue(),
                element.getChild("moeda").getValue(),
                element.getChild("populacao").getValue(),
                element.getChild("area").getValue(),
                element.getChild("crescimentoPopulacao").getValue(),
                element.getChild("cidadesFamosas").getValue(),
                element.getChild("dominio").getValue(),
                element.getChild("idiomasOf").getValue()
        );
    }
    public static void deleteFactosFromFile(String iso) {
        Document factDoc = xmlFile.readXMLFile("factos.xml");
        if(factDoc != null) {
            List<Element> contentList = new ArrayList<>(factDoc.getRootElement().getChildren());
            for (Element factos : contentList) {
                if(factos.getAttributeValue("iso").equalsIgnoreCase(iso)) {
                    factDoc.getRootElement().removeContent(factos);
                    xmlFile.writeToFile(factDoc, "factos.xml");
                }
            }
        }
    }
}