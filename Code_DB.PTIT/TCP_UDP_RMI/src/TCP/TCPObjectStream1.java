package TCP;

import java.io.*;
import java.net.*;
class Laptop implements Serializable {
    private static final long serialVersionUID = 20150711L;
    private int id;
    private String code,name;
    private int quantity;

    public Laptop(int id, String code, String name, int quantity) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    } 
}

public class TCPObjectStream1 {
    public static void main(String[] args) throws Exception {
        Socket sk = new Socket("36.50.135.242",2209);
        ObjectOutputStream oos = new ObjectOutputStream(sk.getOutputStream());
        oos.writeObject("B23DCCN440;y5v4TBi9");
        oos.flush();
        
        ObjectInputStream ois = new ObjectInputStream(sk.getInputStream());
        Laptop laptop = (Laptop) ois.readObject();
        
        String[] name = laptop.getName().trim().split("\\s+");
        String tmp = name[0];
        name[0] = name[name.length-1];
        name[name.length-1] = tmp;
        laptop.setName(String.join(" ", name));
        StringBuilder sb = new StringBuilder(laptop.getQuantity() + "").reverse();
        laptop.setQuantity(Integer.parseInt(sb.toString()));
        
        oos.writeObject(laptop);
        oos.flush();
        sk.close(); 
    }
}