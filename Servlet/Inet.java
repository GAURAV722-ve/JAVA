import java.net.InetAddress;

class Inet{
    public static void main(String[] args) throws Exception{
        InetAddress ip = InetAddress.getByName("www.google.com");
        System.out.println(ip);
    }
}