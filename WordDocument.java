public class WordDocument implements Openable, Printable, Sendable {

    @Override
    public void open(String fileName) {
        System.out.println("Opening Word Document: " + fileName);
    }

    @Override
    public void send(String fileName) {
        System.out.println("Sending Word Document: " + fileName);
    }

    @Override
    public void print(String fileName) {
        System.out.println("Printing Word Document: " + fileName);
    }
}