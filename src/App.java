import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {

        KeyValueStore keyValueStore = new KeyValueStore();

        List<Pair> dsaBootCamps = new ArrayList();
        dsaBootCamps.add(new Pair("title", "DSA-Bootcamp"));
        dsaBootCamps.add(new Pair("price", "10000.00"));
        dsaBootCamps.add(new Pair("enrolled", "true"));
        dsaBootCamps.add(new Pair("estimated_time", "30"));

        try {
            keyValueStore.put("dsa_bootcamp", dsaBootCamps);
        } catch(Exception ex) {
            System.out.println(ex.getMessage());
        }


        System.out.println(keyValueStore.get("dsa_bootcamp"));

        System.out.println(keyValueStore.keys());

        System.out.println(keyValueStore.search("estimated_time", "30"));


        //======================================================


        List<Pair> sdeBootCamps = new ArrayList();
        sdeBootCamps.add(new Pair("title", "SDE-Bootcamp"));
        sdeBootCamps.add(new Pair("price", "10000.00"));
        sdeBootCamps.add(new Pair("enrolled", "false"));
        sdeBootCamps.add(new Pair("estimated_time", "30"));

       
        try {
            keyValueStore.put("sde_bootcamp", sdeBootCamps);
        } catch(Exception ex) {
            System.out.println(ex.getMessage());
        }


        System.out.println(keyValueStore.keys());

        System.out.println(keyValueStore.search("estimated_time", "30"));

        //======================================================


        List<Pair> qaBootCamps = new ArrayList();
        qaBootCamps.add(new Pair("title", "QA-Bootcamp"));
        qaBootCamps.add(new Pair("price", "100001"));
        qaBootCamps.add(new Pair("enrolled", "true"));
        qaBootCamps.add(new Pair("estimated_time", "50"));

       
        try {
            keyValueStore.put("qa_bootcamp", qaBootCamps);
        } catch(Exception ex) {
            System.out.println(ex.getMessage());
        }


    }
}