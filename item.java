/* David Allen
* JFS1226 item superclass
* Everything is item: directory contains items, files are items, terminal manages items*/

public class item {
    private String name, type = "item";
    private directory root;     // This returns the directory that the item belongs to
    //private int size;
    public item(String newname, directory root){    // TODO: add ways to name items
        name = newname;
        this.root = root;
    }
    public item(String newname, String newtype, directory root){
        name = newname;
        type = newtype;
        this.root = root;
    }
    public void setName(String newname){
        name = newname;
    }
    public String getName(){
        return name;
    }
    public String getType(){
        return type;
    }
    public void print(int depth){
        System.out.println(type + " " + name);
    }
    public directory getRoot(){
        return root;
    }
    public void setRoot(directory root){
        this.root = root;
    }
}
