package i_xml.sax;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class PersonenHandler extends DefaultHandler {

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        System.out.println("STARTELEMENT: " + localName);
    }
    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        System.out.println("ENDELEMENT: " + localName);
    }
    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        String s = new String(ch, start, length);
        System.out.println(s.replace(" ","*SPACE*").replace("\n","*LF*"));
    }

}
