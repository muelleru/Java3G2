package global;

import a_verschiedenes.defaults.Defaults;
import a_verschiedenes.initlist.InitList;
import a_verschiedenes.nonnull.NonNull;
import a_verschiedenes.optionaltest.OptionalTest;
import a_verschiedenes.switches.Switches;
import a_verschiedenes.typeinference.TypeInference;
import aufgaben.lambdas.AufgabeLambdas;
import b_klassen.KlassenTest;
import c_lambdas.Lambdas;
import d_funcprog.FuncProg;
import e_generics.Generics;
import f_enums.EnumsTest;
import g_reflections.ReflectionsTest;
import h_serializer.SerializerTest;
import i_xml.dom.DomTest;
import i_xml.jaxb.JAXBTest;
import i_xml.jdom.JDomTest;
import i_xml.sax.SAXTest;

import java.util.List;

public class Main {

    static void main() {
        List<Workable> workerlist = List.of(
                new Defaults(false),
                new NonNull(false),
                new OptionalTest(false),
                new InitList(false),
                new TypeInference(false),
                new Switches(false),
                new KlassenTest(false),
                new Lambdas(false),
                new AufgabeLambdas(false),
                new FuncProg(false),
                new Generics(false),
                new EnumsTest(false),
                new ReflectionsTest(false),
                new SerializerTest(false),
                new SAXTest(false),
                new DomTest(false),
                new JDomTest(false),
                new JAXBTest(true)
        );
        for(Workable worker : workerlist) {
            if(worker.getActive() == true) {
                worker.doWork();
            }
        }

    }

}
