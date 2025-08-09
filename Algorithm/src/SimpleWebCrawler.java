import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;


/**
 * @ClassName: SimpleWebCrawler
 * @Description: TODO
 * @Author: lixiaojia
 * @Date: 2024/9/28 10:14
 * Version：1.0
 */

public class SimpleWebCrawler {

    public static void main(String[] args) {
        String url = "http://baidu.com"; // 目标网站URL
        Set<String> links = fetchLinks(url);
        links.forEach(System.out::println);
    }

    /**
     * 从给定的URL获取所有链接
     * @param url 页面的URL
     * @return 所有链接的集合
     */
    private static Set<String> fetchLinks(String url) {
        Set<String> links = new HashSet<>();
        try {
            Document doc = Jsoup.connect(url).get();
            Elements linkElements = doc.select("a[href]");
            for (Element link : linkElements) {
                links.add(link.attr("abs:href")); // 获取绝对路径的链接
            }
        } catch (IOException e) {
            System.err.println("Error fetching the URL: " + url);
            e.printStackTrace();
        }
        return links;
    }
}
