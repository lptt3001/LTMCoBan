package TCP;

public class Laptop implements java.io.Serializable {
    private static final long serialVersionUID = 20150711L;
    public int id, quantity;
    public String code, name;

    public Laptop(int id, String code, String name, int quantity) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.quantity = quantity;
    }
}
