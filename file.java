public class file extends item{
    private String content;
    public file(String newname){
        super(newname, "file");
    }
    public file(String newname, String c){
        super(newname, "file");
        content = c;
    }
    public void setContent(String c){
        content = c;
    }
    public void addContent(String c){
        String.join(content, c);
    }
    public String getContent(){
        return content;
    }
    public void print(int depth){
        super.print(depth);
        System.out.println('\t' + content.length());
    }
}
