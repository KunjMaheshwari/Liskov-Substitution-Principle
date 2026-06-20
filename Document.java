public class Document{
    private String title;
    private String fileName;

    public Document(String title, String fileName){
        this.title = title;
        this.fileName = fileName;
    }

    public String getTitle(){
        return title;
    }
    
    public String getfileName(){
        return fileName;
    }
}