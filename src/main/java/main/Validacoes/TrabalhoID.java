/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.Validacoes;

import main.FrameTP;
import java.io.IOException;
import org.jdom2.Document;

/**
 *
 * @author guizi
 */
public class TrabalhoID {
    public static void main(String[] args) throws IOException{
           FrameTP.main(args);

        int x = validarXML.validarDocumentoDTD("paises.xml", "paises.dtd");
        int y = validarXML.validarDocumentoDTD("factos.xml", "factos.dtd");
        validarXML.validarDocumentoXSD("paises.xml", "paises.xsd");
        validarXML.validarDocumentoXSD("factos.xml", "factos.xsd");
    }
}
