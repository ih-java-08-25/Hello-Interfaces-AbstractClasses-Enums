package combo;

public class Main {
    public static void main(String[] args) {
        Shareable document = new PdfDocument("Team briefing", "Hello team we are meeting after tomorrow to ...");
        document.share("team@company.com");
        // If I want to use methods that are part of Document I have to create the variable as such (or casting)
        // System.out.println("The title of the document is: " + document.getTitle());
    }
}
