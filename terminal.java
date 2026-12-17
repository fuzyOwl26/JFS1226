/* David Allen
* JFS1226 terminal
* This starts up the command line interface for the JFileSystem */
directory root = new directory("~", null);
void main() throws Exception {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st;
    String username = "localuser";

    String in, path = root.getName();    //path does not work yet
    item it;
    file fi;
    directory di = root, cd;    // di is the current directory, cd is the changing directory


    while (true) {      // it loops yay
        System.out.print(username + "@JFS1226:" + path + "$ ");     // WHY AM I ALWAYS IN ROOT
        in = br.readLine();
        st = new StringTokenizer(in);
        String stac = st.nextToken();

        switch (stac) {
            case "check":
                if (st.hasMoreTokens()){
                    stac = st.nextToken();
                } else {
                    System.out.print("check: enter name:  ");
                    stac = br.readLine();
                }
                it = di.getitem(stac);
                if (it != null){
                    System.out.println(it.getName());
                    System.out.println(it.getType());
                }
                break;
            case "print":
                if (st.hasMoreTokens()){
                    stac = st.nextToken();
                } else {
                    System.out.print("print: enter name:  ");
                    stac = br.readLine();
                }
                if (stac.isEmpty() || stac.equals(".")){
                    it = di;
                } else {
                    try {
                        it = di.getitem(stac);
                        it.getType();
                    } catch (NullPointerException e) {
                        System.out.println("null");
                        break;
                    }
                }
                if (st.hasMoreTokens()){
                    stac = st.nextToken();
                } else {
                    System.out.print("print: Do recursive? (y/n/#):  ");    // number of iterations to recurse
                    stac = br.readLine();
                }
                if (stac.matches(".*[yY].*")) it.print(-1);     // will print all nested directories, not recommended for the Library of Babel
                else if (stac.matches(".*[0-9].*")) it.print(Integer.parseInt(stac));   // will print nested directories up to a specific iteration
                else it.print(0);   // print
            case "ls":
                System.out.println(ls(di));
                break;
            case "cd":
                // Get name of target directory
                if (st.hasMoreTokens()) stac = st.nextToken();
                else{
                    System.out.print("cd: Enter directory (blank to cancel):  ");
                    stac = br.readLine();
                }
                // acquire target directory
                if (stac.equals("..")) {di = di.getRoot();}
                else if (stac.equals("~")) {di = root;}
                else {
                    cd = (directory) di.getitem(stac, "directory");     // gets from current directory
                    // getItem fixed, have yet to test cd
                    // System.out.println("in " + cd.getType() + " " + cd.getName());
                    try {
                        path = getPath(cd);    //
                        di = cd;
                        System.out.println("success; in directory " + di + ", filepath is " + path);
                    } catch (NullPointerException e) {
                        System.out.println(e.getMessage());
                        break;
                    }
                }

                break;
            case "ni":
                if (st.hasMoreTokens()) {
                    in = st.nextToken();
                } else {
                    in = newName("item");
                }
                di.addcontent(prepareItem(in, di));
                System.out.println(ls(di));
                break;
            case "nd":
                if (st.hasMoreTokens()) {
                    in = st.nextToken();
                } else {
                    in = newName("directory");
                }
                di.addcontent(prepareDirectory(in, di));
                System.out.println(ls(di));
                break;
            case "nf":
                if (st.hasMoreTokens()) {
                    in = st.nextToken();
                } else {
                    in = newName("file");
                }
                di.addcontent(prepareFile(in, di));
                System.out.println(ls(di));
                break;
            case "date":
                // TODO: java get date
                System.out.println("idk lmao");
            case null:
            case "":
                break;
            case "username":
                if (st.hasMoreTokens()) {
                    username = st.nextToken();
                } else {
                    System.out.print("Enter new username:  ");
                    username = br.readLine();
                }
                break;
            case "exit":
            default:
                System.out.println("ERROR: The term \"" + stac + "\" is not a valid command");
                // TODO: "similar commands are:"
        }
    }
}
String ls(directory di){
    ArrayList<item> dl = di.getcontent();
    String out = "Name\t\tType\n----\t\t----";

    if (!dl.isEmpty()) {
        int i, li = dl.indexOf(dl.getLast());
        item it;
        for (i = 0; i <= li; i++) {
            it = dl.get(i);
            out = String.join("\n", out, it.getName());
            out = String.join("\t\t", out, it.getType());
        }
    }
    return String.join("", out, "\n");
}
//String ls(directory di, String option){}
String getPath(directory directory){
    String path = directory.getName();
    while (!directory.getName().equals("~")){
        directory = directory.getRoot();
        path = directory.getName() + "/" + path; //String.join("/", path, directory.getName());
    }
    return path;
}
directory cd(String s){
    directory di = null;

    return di;
}

item prepareItem(String name, directory di){
    return new item(name, di);
}
file prepareFile(String name, directory di){
    return new file(name, di);
}
directory prepareDirectory(String name, directory di){
    return new directory(name, di);
}
directory getRoot(){
    return this.root;
}
String newName(String type) throws Exception{   // TODO: prevent duplicates
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    System.out.print("Enter name of new " + type + ":  ");
    return br.readLine();
}
