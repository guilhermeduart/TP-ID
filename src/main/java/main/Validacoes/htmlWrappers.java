package main.Validacoes;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import main.PaisesFactos.Paises;
import main.PaisesFactos.Factos;
        
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author guizi
 */
public class htmlWrappers{
    //Paises
    private static final String ISO = "<tr><th[^>]*><a[^>]*>ISO 3166 code</a></th><td[^>]*><a[^>]*>([A-Z]{2})</a></td></tr>";
    private static final String NOME = "<span[^>]*class=\"mw-page-title-main\"[^>]*>([A-Za-z ]*)</span>";

    private static final String PRESIDENTE = "<tr[^>]*>.*?>President<.*?</th><td[^>]*>.*?<a[^>]*title=\"([A-Za-z ]*)\"[^>]*>";
    private static final String HINO_NOME = "<td[^>]*class=\"[^\"]*anthem[^\"]*\">.*?<a[^>]*title=\"([^\"]*)\">.*?</a>.*?<audio";
    private static final String BANDEIRA = "<a[^>]*title=\"Flag of [A-Za-z ]*\"[^>]*><img[^>]*src=\"([^\"]*)\"[^>]*></a>";

    //Factos
    private static final String CAPITAL = "<td>[.\\s]*?Capital[.\\s]*?</td>[.\\s]*?<td[^>]*>[.\\s]*?([a-zA-Z\\s,]*)[.\\s]*?</td>";
    private static final String MOEDA = "<td>[.\\s]*?Currency[.\\s]*?</td>[.\\s]*?<td[^>]*>[.\\s]*?([a-zA-Z\\s,()]*)[.\\s]*?</td>";
    private static final String AREA = "<td>[.\\s]*?Total Area[.\\s]*?</td>[.\\s]*?<td>.*?(<br>|<br/>)\\s([0-9,0-9\\s a-zA-z]*)[.\\s]*?</td>";
    private static final String POPULACAO = "<td>[.\\s]*?Population[.\\s]*?</td>[.\\s]*?<td[^>]*>[.\\s]*?([A-Za-z0-9,\\s]*)[.\\s]*?</td>";
    private static final String CRESCIMENTOPOPULACAO = "<td>[.\\s]*?Population Growth Rate[.\\s]*?</td>[.\\s]*?<td[^>]*>[.\\s]*?([0-9%\\.\\s]*)</td>";
    private static final String CIDADESFAMOSAS = "<td>[.\\s]*?Population in Major Urban Areas[.\\s]*?</td>[.\\s]*?<td[^>]*>(.*?)</td>";
    private static final String CR_TopGLANGUAGE = "<td>[.\\s]*?Predominant Language[.\\s]*?</td>[.\\s]*?<td[^>]*>(.*?)</td>";
    private static final String INTERNET = "<tr><th[^>]*><a[^>]*>Internet TLD</a></th><td[^>]*><a[^>]*>([a-z.]*)</a></td></tr>";



    private static String getHTMLPage(String link) throws IOException{
        if (link.isEmpty()) {
            return "";
        }
        URL url = new URL(link);

        URLConnection ligacao = url.openConnection();
        BufferedReader in = new BufferedReader(new InputStreamReader(ligacao.getInputStream(), StandardCharsets.UTF_8));
        
        StringBuilder sb = new StringBuilder();
        String linha;

        while ((linha = in.readLine()) != null) {
            sb.append(linha).append(System.lineSeparator());
        }
        in.close();

        return sb.toString();
    }
    public static Paises getPaisesFromWeb(String paises) {
        try {
            String htmlPage = getHTMLPage("https://en.wikipedia.org/wiki/" + URLEncoder.encode(paises,"UTF-8").replace("+", "_"));


            Pattern pattern;
            Matcher matcher;

            String iso = "N/A";
            String nome = "N/A";
            String nomePresidente = "N/A";
            String linkBandeira = "N/A";
            String hino = "N/A";



            //ISO
            pattern = Pattern.compile(ISO, Pattern.DOTALL);
            matcher = pattern.matcher(htmlPage);
            if(matcher.find()) iso = matcher.group(1);

            //Nome
            pattern = Pattern.compile(NOME);
            matcher = pattern.matcher(htmlPage);
            if(matcher.find()) nome = matcher.group(1);

            //Bandeira
            pattern = Pattern.compile(BANDEIRA);
            matcher = pattern.matcher(htmlPage);
            if(matcher.find()) linkBandeira = "https:" + matcher.group(1);



            //Presidente
            pattern = Pattern.compile(PRESIDENTE);
            matcher = pattern.matcher(htmlPage);
            if(matcher.find()) nomePresidente = matcher.group(1);

            //Nome Hino
            pattern = Pattern.compile(HINO_NOME);
            matcher = pattern.matcher(htmlPage);
            if(matcher.find()) hino = matcher.group(1);


            return new Paises(paises, iso, nome, nomePresidente, linkBandeira, hino);

        } catch(Exception e) {
            e.printStackTrace();
            System.out.println("Erro!");
        }

        return null;
    }
    public static Factos getFactosFromWeb(String pais) {
        try {
            String htmlPage = getHTMLPage("https://web.archive.org/web/20231130205007/https://www.countryreports.org/country/" + URLEncoder.encode(pais,"UTF-8").replace("+", "") + ".htm");
            String wikiPage = getHTMLPage("https://en.wikipedia.org/wiki/" + URLEncoder.encode(pais,"UTF-8").replace("+", "_"));

            Pattern pattern;
            Matcher matcher;

            String iso = "N/A";
            String nome = "N/A";
            String capital = "N/A";
            String populacao = "N/A";
            String area = "N/A";
            String moeda = "N/A";
            String dominio = "N/A";
            String crescimentoPopulacao = "N/A";
            String cidadesFamosas = "N/A";
            String idiomasOf = "N/A";

            //Parse ISO
            pattern = Pattern.compile(ISO);
            matcher = pattern.matcher(wikiPage);
            if(matcher.find()) iso = matcher.group(1);

            //Parse Nome
            pattern = Pattern.compile(NOME);
            matcher = pattern.matcher(wikiPage);
            if(matcher.find()) nome = matcher.group(1);

            // Parse Moeda
            pattern = Pattern.compile(MOEDA, Pattern.DOTALL);
            matcher = pattern.matcher(wikiPage);
            if(matcher.find()) moeda = matcher.group(1);

            // Parse Capital
            pattern = Pattern.compile(CAPITAL, Pattern.DOTALL);
            matcher = pattern.matcher(htmlPage);
            if(matcher.find()) capital = matcher.group(1);

            // Parse Area
            pattern = Pattern.compile(AREA, Pattern.DOTALL);
            matcher = pattern.matcher(htmlPage);
            if(matcher.find()) area = matcher.group(1);

            // Parse População
            pattern = Pattern.compile(POPULACAO, Pattern.DOTALL);
            matcher = pattern.matcher(htmlPage);
            if(matcher.find()) populacao = matcher.group(1);

            // Parse Crescimento População
            pattern = Pattern.compile(CRESCIMENTOPOPULACAO,Pattern.DOTALL);
            matcher = pattern.matcher(htmlPage);
            if(matcher.find()) crescimentoPopulacao = matcher.group(1);

            // Parse Cidade Famosas
            pattern = Pattern.compile(CIDADESFAMOSAS, Pattern.DOTALL);
            matcher = pattern.matcher(htmlPage);
            if(matcher.find()) cidadesFamosas = matcher.group(1);


            // Parse Lista de idiomas
            pattern = Pattern.compile(CR_TopGLANGUAGE, Pattern.DOTALL);
            matcher = pattern.matcher(htmlPage);
            if(matcher.find()) idiomasOf = matcher.group(1);



            //Parse Dominio
            pattern = Pattern.compile(INTERNET, Pattern.DOTALL);
            matcher = pattern.matcher(wikiPage);
            if(matcher.find()) dominio = matcher.group(1);

            return new Factos(iso, nome, capital, moeda, populacao, area, crescimentoPopulacao, cidadesFamosas, dominio, idiomasOf);

        } catch(Exception e) {
            e.printStackTrace();
            System.out.println("Erro!");
        }

        return null;
    }
}