public class PdfDocument implements Openable, Printable, Sendable {

    @Override
    public void open(String fileName) {
        System.out.println("Opening PDF: " + fileName);
    }

    @Override
    public void send(String fileName) {
        System.out.println("Sending PDF: " + fileName);
    }

    @Override
    public void print(String fileName) {
        System.out.println("Printing PDF: " + fileName);
    }
}