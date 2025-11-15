package com.example.votoinformado;

import com.example.votoinformado.models.Noticia;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilderFactory;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class NoticiasFetcher {

    // Função auxiliar segura para ler tags sem crash
    private static String read(Element e, String tag) {
        NodeList list = e.getElementsByTagName(tag);
        if (list.getLength() == 0) return "";
        Node n = list.item(0);
        return n != null ? n.getTextContent() : "";
    }

    private static String extrairImagem(String html) {
        if (html == null) return null;
        String url = null;
        // Regex para encontrar src="URL"
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("<img[^>]+src=[\"']([^\"']+)[\"']").matcher(html);
        if (m.find()) {
            url = m.group(1);
        }
        return url;
    }

    public static List<Noticia> buscarNoticias() {
        List<Noticia> noticias = new ArrayList<>();

        try {
            String rssURL = "https://www.rtp.pt/noticias/rss/politica";
            Document doc = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(new URL(rssURL).openStream());

            doc.getDocumentElement().normalize();
            NodeList items = doc.getElementsByTagName("item");

            for (int i = 0; i < items.getLength(); i++) {

                Element item = (Element) items.item(i);

                String titulo    = read(item, "title");
                String link      = read(item, "link");
                String descricao = read(item, "description");
                String data      = read(item, "pubDate");
                String imagemUrl = extrairImagem(descricao);
                descricao = descricao.replaceAll("<.*?>", ""); // remove todas as tags <...>

                noticias.add(new Noticia(titulo, link, descricao, data,imagemUrl));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return noticias;
    }
}
