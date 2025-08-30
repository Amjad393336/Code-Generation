package Symbol;

import java.util.HashMap;
import java.util.Map;

public class SymbolTable_SelectProduct {
    Map<String, Row_selectedProduct> rows = new HashMap<>();


    public void addRow(String type,String value ) {
        Row_selectedProduct rowSelectedProduct =new Row_selectedProduct(type,value);
        this.rows.put(value, rowSelectedProduct);
    }
    public void print() {
        System.out.println("----------------------Symbol Table----------------------------------");
        System.out.println("Type\t\t\t\t\t\t\t\tValue");
        System.out.println("------------------------------------------------------------------------------");
        for (Row_selectedProduct rowSelectedProduct : rows.values()) {
            System.out.println(rowSelectedProduct.getType() +"\t\t\t"+'|'+"\t\t\t"+ rowSelectedProduct.getValue());
        }
    }
}