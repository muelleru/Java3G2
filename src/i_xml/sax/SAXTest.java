package i_xml.sax;

import global.Workable;

import javax.xml.parsers.SAXParserFactory;

public class SAXTest extends Workable {

    public SAXTest(boolean active) {
        super(active);
    }

    void test1() {
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl",
                    true);




        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void doWork() {
        test1();
    }
}
