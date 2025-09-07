import java.io.FileInputStream;
import java.io.IOException;

class f1 {
    public static void main(String[] args) {

        String file="demo.txt";
        try {
            FileInputStream fis = new FileInputStream(file);
            int data = fis.read();
            while (data != -1) {
                System.out.print((char) data);
                data = fis.read();
            }
            fis.close();
        } catch (IOException e) {
            System.out.println("File not found or unable to read");
        }
    }
}
