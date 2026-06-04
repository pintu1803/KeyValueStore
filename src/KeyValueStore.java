
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class KeyValueStore {

    private Map<String, ValueObject> map;

    public KeyValueStore() {
        map = new LinkedHashMap<>();
    }
    
    public void put(String key, List<Pair> listOfAttributePairs) throws Exception {
        Map<String, Object> values = new LinkedHashMap<>();

        if( map.size() == 0 || (validateTypeOfAttributes(listOfAttributePairs)) ) {    
            for(Pair pair : listOfAttributePairs) {
                values.put(pair.getAttribute(), determineTypeOfAttributeValue(pair.getValue()));
            }
            map.put(key, new ValueObject(values));
        } else {
            throw new Exception("Data Type Error");
        }
    }

    public boolean validateTypeOfAttributes(List<Pair> listOfAttributePairs) {
        Map.Entry<String, ValueObject> first = map.entrySet().iterator().next();
        ValueObject refObject = first.getValue();

        for(Pair pair : listOfAttributePairs) {
            Object obj1 = refObject.getAttribute(pair.getAttribute());
            Object obj2 = determineTypeOfAttributeValue(pair.getValue());

            if( !obj1.getClass().equals(obj2.getClass()) ) {
                return false;
            }
        }

        return true;
    }

    public String get(String key) {
        return map.get(key).toString();
    }

    public void delete(String key) {
        map.remove(key);
    }

    public String search(String attributeKey, String attributeValue) {
        String keyList = "";
        for(Map.Entry<String, ValueObject> entry : map.entrySet()) {
            if(entry.getValue().containsPair(attributeKey, attributeValue)) {
                keyList += entry.getKey() + ",";
            }
        }
        return keyList.length() > 1 ? keyList.substring(0, keyList.length()-1) : keyList;
    }


    public String keys() {
        String allKeys = "";
        for(Map.Entry<String, ValueObject> entry : map.entrySet()) {
            allKeys += entry.getKey() + ",";
        }
        return allKeys = allKeys.substring(0, allKeys.length()-1);
    }

    private Object determineTypeOfAttributeValue(String attributeValue) {

        Object attributeTypeValue;
        if(attributeValue.matches("-?\\d+")) {
            attributeTypeValue =  Integer.parseInt(attributeValue);
        } else if(attributeValue.matches("-?\\d+\\.\\d+")) {
            attributeTypeValue =  Double.parseDouble(attributeValue);
        } else if ("true".equalsIgnoreCase(attributeValue) ||  "false".equalsIgnoreCase(attributeValue)) {
            attributeTypeValue =  Boolean.parseBoolean(attributeValue);
        } else {
            attributeTypeValue = attributeValue;
        }

        return attributeTypeValue;
    }
}


/*

The Key-Value store should expose the following functions:
get(String key) => Should return the value (object with attributes and their values). Return null if key not present
search(String attributeKey, String attributeValue) => Returns a list of keys that have the given attribute key, value pair.
put(String key, List<Pair<String, String>> listOfAttributePairs) => Adds the key and the attributes to the key-value store. If the key already exists then the value is replaced.
delete(String key) => Deletes the key, value pair from the store.
keys() => Return a list of all the keys

*/