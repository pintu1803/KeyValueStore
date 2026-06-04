import java.util.Map;
import java.util.List;

public class ValueObject {
    private Map<String, Object> values;

    public ValueObject(Map<String, Object> values) {
        this.values = values;
    }

    public boolean containsPair(String attributeKey, String attributeValue) {
        for(Map.Entry<String, Object> entry : values.entrySet()) {
            if(entry.getKey().equals(attributeKey) && entry.getValue().toString().equals(attributeValue)) {
                return true;
            }
        }
        return false;
    }

    public Object getAttribute(String attributeKey) {
        return values.get(attributeKey);
    }

    @Override
    public String toString() {
        String finalString = "";

        for(Map.Entry<String, Object> entry : values.entrySet()) {
            finalString += entry.getKey() + " : " + entry.getValue().toString() + ", ";
        }

        return finalString = finalString.substring(0, finalString.length()-2);

    }

}

