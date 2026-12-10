/* David Allen
* JFS1226 terminal
* This starts up the command line interface for the JFileSystem */
void main() throws Exception {
    directory root = new directory("~", null);
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st;
    String username = "localuser";

    String in;
    item it;
    file fi;
    directory di = root, cd;


    while (true) {      // it loops yay
        System.out.print(username + "@JFS1226:" + di.getName() + "$ "); // nd amog; cd amog -> di.getname(): null
        in = br.readLine();
        st = new StringTokenizer(in);
        String stac = st.nextToken();

        switch (stac) {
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
                if (stac == "..") {di = di.getRoot();}
                else if (stac == "~") {di = root;}
                else {
                    di = (directory) di.getitem(stac, "directory");     // gets from current directory
                }

                break;
            case "ni":
                if (st.hasMoreTokens()) {
                    in = st.nextToken();
                } else {
                    in = newName("item");
                }
                di.addcontent(prepareItem(in));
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
                di.addcontent(prepareFile(in));
                System.out.println(ls(di));
                break;
            case "date":
                // TODO: java get date
                System.out.println("idk lmao");
            case null: break;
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
directory cd(String s){
    directory di = null;

    return di;
}

item prepareItem(String name){
    return new item(name);
}
file prepareFile(String name){
    return new file(name);
}
directory prepareDirectory(String name, directory di){
    return new directory(name, di);
}
String newName(String type) throws Exception{   // TODO: prevent duplicates
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    System.out.print("Enter name of new " + type + ":  ");
    return br.readLine();
}
