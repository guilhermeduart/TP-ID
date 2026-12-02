/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.Validacoes;



import org.jdom2.*;
import org.jdom2.output.Format;
import org.jdom2.output.XMLOutputter;
import org.jdom2.input.SAXBuilder;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.logging.Logger;
import java.util.logging.Level;
import javax.swing.JComboBox;

/**
 *
 * @author guizi
 */
public class xmlFile {
    public static void main(String[] args) {
        // Criar um documento XML com base nos dados do país
        Document doc = criarDocumentoXML();
        writeToFile(doc, "paises.xml");

        // Criar um JComboBox
        JComboBox<String> jComboBox1 = new JComboBox<>();

        // Ler o arquivo XML e popular o JComboBox1
        popularComboBox("paises.xml", jComboBox1);
    }

    public static Document criarDocumentoXML() {
        // Criar um elemento root
        Element root = new Element("paises");

        // Criar um documento com o root element
        Document doc = new Document(root);
        return doc;
    }

    public static void writeXMLToFileValid(Document doc, String filename) {

        writeToFile(doc, filename + ".xml");

    }

    public static void writeToFile(Document doc, String filename) {
        OutputStreamWriter writer = null;
        try {
            //Define o formato de saida
            //O caracter de indentacao pode ser diferente (e.g. \t)
            Format outputFormat = Format.getPrettyFormat();
            outputFormat.setIndent("\t");
            outputFormat.setEncoding("utf-8"); //
            //Prepara o XMLOutputter
            XMLOutputter outputter = new XMLOutputter(outputFormat);
            writer = new OutputStreamWriter(new FileOutputStream(filename), "utf-8");
            outputter.output(doc, writer);
            writer.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        } finally {
            try {
                writer.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void popularComboBox(String filename, JComboBox comboBox) {
        Document doc = readXMLFile(filename);
        if (doc != null) {
            Element root = doc.getRootElement();
            for (Element pais : root.getChildren("pais")) {
                comboBox.addItem(pais.getChildText("iso"));
            }
        }
    }

    public static Document readXMLFile(String filename) {
        try {
            File file = new File(filename);
            InputStreamReader stream = new InputStreamReader(new FileInputStream(file), "utf-8");
            Reader reader = new BufferedReader(stream);
            SAXBuilder builder = new SAXBuilder();
            return builder.build(reader);
        } catch (JDOMException | IOException ex) {
            System.out.println("Ficheiro XML nao existe");
            //ex.printStackTrace();
            return null;
        }
    }

    public static boolean validarXSLT(String filename) {
        return false;
    }
}
