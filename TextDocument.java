public class TextDocument implements Openable, Sendable {

    @Override
    public void open(String fileName) {
        System.out.println("Opening text file: " + fileName);
    }

    @Override
    public void send(String fileName) {
        System.out.println("Sending text file: " + fileName);
    }
}