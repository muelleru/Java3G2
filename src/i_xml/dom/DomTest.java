package i_xml.dom;

import global.Workable;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public class DomTest extends Workable {

    public DomTest(boolean active) {
        super(active);
    }

    void test1() {
         try {
             DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
             factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl",
                     true);
             DocumentBuilder parser = factory.newDocumentBuilder();
             Document document = parser.parse("data.xml"); // baut den Objekt-Baum auf

             // Document Object Model (DOM)
             // Gesamtes Document: Document
             // Ein Knoten:        Node
             // Ein Xml-Element:   Element

             Node blubb = document.getElementById("p1"); // Funktioniert nur mit definierten Ids
             NodeList nodes = document.getElementsByTagName("person");
             Element root = document.getDocumentElement();
             System.out.println("ROOT: " + root.getTagName());
             System.out.println("Content: " + root.getTextContent());

             System.out.println("p1: " + blubb); // vermutlich NULL


         } catch (Exception e) {
             e.printStackTrace();
         }
    }

    @Override
    public void doWork() {
test1();
    }

}
