package i_xml.jaxb;

import jakarta.xml.bind.annotation.adapters.XmlAdapter;

import java.time.LocalDate;

public class LocalDateAdapter extends XmlAdapter<String, LocalDate> {
    @Override
    public LocalDate unmarshal(String s) throws Exception {
       // Split oder RegEx oder ?
       return LocalDate.parse(s); // ???
       //s.split("-");
    }

    @Override
    public String marshal(LocalDate localDate) throws Exception {
        return "%d-%02d-%02d".formatted(
                localDate.getYear(),
                localDate.getMonth().getValue(),
                localDate.getDayOfMonth()
                );
    }
}
