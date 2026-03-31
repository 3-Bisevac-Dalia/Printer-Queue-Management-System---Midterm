public class Document {
    private String name;
    private int pages;

    //Default constructor
    public Document() {
        name = "";
        pages = 0;
    }

    //Full constructor
    public Document(String name, int pages) {
        this.name = name;
        this.pages = pages;
    }

    //Getters
    public String getName() {
        return name;
    }

    public int getPages() {
        return pages;
    }

    //Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    //toString
    public String toString() {
        return "Document: " + name + " (" + pages + " pages)";
    }

    //equals
    @Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;

    Document other = (Document) obj;
    return this.name.equals(other.name);
}
}