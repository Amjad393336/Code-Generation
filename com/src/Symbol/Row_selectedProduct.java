package Symbol;

public class Row_selectedProduct {
    String type;
    String value;

    public Row_selectedProduct(String type, String value) {
        this.type = type;
        this.value = value;
    }

    public String getType() {

        return type;
    }

    public void setType(String type) {

        this.type = type;
    }

    public String getValue() {

        return value;
    }

    public void setValue(String value) {

        this.value = value;
    }
}
