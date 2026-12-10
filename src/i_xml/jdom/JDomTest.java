package i_xml.jdom;

import global.Workable;
import org.jdom2.*;
import org.jdom2.input.SAXBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class JDomTest extends Workable {
    record Person(String id, String vorname, String nachname, int alter) { }

    public JDomTest(boolean active) {
        super(active);
    }
    void test1() {
        List<Person> allePersonen = new ArrayList<>();
        try {
            SAXBuilder builder = new SAXBuilder();
            builder.setFeature("http://apache.org/xml/features/disallow-doctype-decl",
                    true);
            Document document = builder.build("data.xml");
            Element root = document.getRootElement(); //<personen>
            for(Element xPerson : root.getChildren("person")) {
                Attribute atId = xPerson.getAttribute("Id");
                String id = atId == null ? "" : atId.getValue();
                var liste = xPerson.getChildren("vorname");
                String vn = liste.size() == 0 ? "Max" : liste.getFirst().getText();
                String nn = xPerson.getChildren("nachname").getFirst().getText();
                int alter = Integer.parseInt(xPerson.getChildren("alter").getFirst().getText());
                Person person = new Person(id,vn,nn,alter);
                allePersonen.add(person);
            }
            allePersonen.forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public void doWork() {
    test1();
    }
}
