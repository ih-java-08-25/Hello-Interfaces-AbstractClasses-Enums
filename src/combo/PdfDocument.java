package combo;

public class PdfDocument extends Document {

    PdfDocument(String title, String content) {
        super(title, content);
    }

    @Override
    public void share(String target) {
        System.out.println("Sharing " + getTitle() + " as PDF with content:\n" + getContent());
    }
}
