import java.util.ArrayList;

public class directory extends item{
    private ArrayList<item> content;
    private directory root;
    public directory(String newname, directory di){
        super(newname, "directory");
        content = new ArrayList<item>();
        root = di;
    }
    public void addcontent(item i){
        content.add(i);
    }
    public ArrayList<item> getcontent(){
        return content;
    }
    public item getitem(int index){
        item it = content.get(index);
        return it;
    }
    public item getitem(String name){
        item it = null, t; int i = 0;
        String itt, itn;
        System.out.println("directory.getitem: Searching " + this.getName() + ".content for item " + name + "...");

        while (it == null && i > -1){
            try {
                t = content.get(i);
                System.out.println("directory.getitem: content.get(" + i + "): " + t.getType() + " " + t.getName());
                if (t.getName().equals(name)){
                    it = t;
                    System.out.println("directory.getitem: found " + t.getType() + " " + t.getName());
                }
                i++;
            } catch (IndexOutOfBoundsException e){
                i = -1;
                System.out.println("directory.getitem: did not find item " + name + " in directory " + this.getName());
            }
        }

        return it;
    }
    public item getitem(String name, String type){
        item it = null, t; int i = 0;
        while (it != null){
            t = content.get(i);
            if (t.getName().equals(name) && t.getType().equals(type)){
                it = t;
            }
            i++;
        }
        return it;
    }
    public void setRoot(directory di){
        root = di;
    }
    public directory getRoot(){
        return root;
    }
    /*
    public String getPath(String p){    // This is not recursion unless you can put a directory inside itself
        String path = String.join("\\", this.getName(), p);
        if (root != null) path = root.getPath(path);
        return path;
    }*/
}
