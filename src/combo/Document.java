package combo;

public abstract class Document implements Shareable {
    private String title;
    private String content;

    Document(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = Document.this.content;
    }

    // ****I don't do this here because I have it in my Shareable class****
    // public abstract void share(String target);
}
