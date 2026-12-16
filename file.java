public class file extends item{
    private String content;
    public file(String newname, directory root){
        super(newname, "file", root);
    }
    public file(String newname, String c, directory root){
        super(newname, "file", root);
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
