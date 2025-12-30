package Helper;

public class Item {
    private int key;
    private String value;

    // HATAYI ÇÖZEN KISIM: Bu yapıcı metot (constructor) mutlaka olmalı
    public Item(int key, String value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public String toString() {
        return this.value; // ComboBox'ta ID yerine ismin görünmesini sağlar
    }

    // Getter ve Setter metotları
    public int getKey() { return key; }
    public void setKey(int key) { this.key = key; }
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}