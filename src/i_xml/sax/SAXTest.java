package i_xml.sax;

import global.Workable;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;

public class SAXTest extends Workable {

    public SAXTest(boolean active) {
        super(active);
    }

    void test1() {
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl",
                    true);
            SAXParser parser = factory.newSAXParser();
            File f = new File("data.xml");
            parser.parse(f, new PersonenHandler());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void doWork() {
        test1();
    }
}
