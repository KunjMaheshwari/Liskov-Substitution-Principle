public class Main {
    public static void main(String[] args) {

        Openable txtDoc = new TextDocument();
        txtDoc.open("notes.txt");

        Printable pdfDoc = new PdfDocument();
        pdfDoc.print("report.pdf");

        Printable wordDoc = new WordDocument();
        wordDoc.print("resume.docx");
    }
}