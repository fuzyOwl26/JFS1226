/* David Allen
* JFS1226 item superclass
* Everything is item: directory contains items, files are items, terminal manages items*/

public class item {
    private String name, type = "item";
    //private int size;
    public item(String newname){    // TODO: add ways to name items
        name = newname;
    }
    public item(String newname, String newtype){
        name = newname;
        type = newtype;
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
}
