import logic.Reader;
import logic.Writer;
import models.Resource;

public class Main {
    public static void main(String[] args) {
        Resource resource = new Resource();

        Reader l1 = new Reader(resource, "Reader: 1");
        Reader l2 = new Reader(resource, "Reader: 2");
        Writer e1 = new Writer(resource, "Writer: 1");

        l1.start();
        l2.start();
        e1.start();
    }
}