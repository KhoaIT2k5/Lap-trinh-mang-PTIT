package UDP;
import java.util.*;
import java.io.*;
import java.net.*;
class Student implements Serializable {
    private static final long serialVersionUID = 20171107;
    private String id,code,name,email;

    public Student(String id, String code, String name, String email) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.email = email;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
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
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
public class UDPObject1{
    public static void main(String[] args) throws Exception  {
        DatagramSocket sk = new DatagramSocket();
        InetAddress add = InetAddress.getByName("36.50.135.242");
        byte[] req = ";B23DCCN440;Zp6pSmxQ".getBytes();
        sk.send(new DatagramPacket(req,req.length,add,2209));
        
        byte[] buf = new byte[4096];
        DatagramPacket dp = new DatagramPacket(buf,buf.length);
        sk.receive(dp);
        byte[] full = dp.getData();
        int total = dp.getLength();
        String requestId = new String(full,0,8);
        ByteArrayInputStream bais = new ByteArrayInputStream(full,8,total);
        ObjectInputStream ois = new ObjectInputStream(bais);
        Student student = (Student) ois.readObject();
        
        String[] name = student.getName().trim().toLowerCase().split("\\s+");
        StringBuilder sb1 = new StringBuilder();
        for(String x : name) {
            sb1.append(x.substring(0,1).toUpperCase())
                    .append(x.substring(1).toLowerCase()).append(" ");
        }
        student.setName(sb1.toString().trim());
        
        StringBuilder sb2 = new StringBuilder(name[name.length-1].toLowerCase());
        for(int i=0 ; i<name.length-1 ; i++) 
            sb2.append(name[i].substring(0,1).toLowerCase());
        sb2.append("@ptit.edu.vn");
        student.setEmail(sb2.toString().trim());
        
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        baos.write(full,0,8);
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(student);
        byte[] res = baos.toByteArray();
        sk.send(new DatagramPacket(res,res.length,add,2209));
        sk.close();
    }
}
