import java.util.StringTokenizer;

/* David Allen  12/18/2026
* JFS1226 - InputValidator
* This object will ensure that inputs do not contain undesirable characters, and more
* It will also work with syntax by separating commands*/
public class InputValidator {
    String content, filter;
    public InputValidator(String input, String chars){  // this constructor is used to verify names I guess
        content = input;
        filter = ".*[" + chars + "].*";
    }
    public InputValidator(String input){    // this constructor will parse an entire raw command input
        content = input;

        StringTokenizer st = new StringTokenizer(input);

    }
    public boolean validChars(String chars){
        return content.matches(".*[" + chars + "].*");
    }
    public boolean validChars(){
        return content.matches(filter);
    }
    public boolean validWords(String[] dictionary, String input){
        int i, l = dictionary.length;
        for (i = 0; i > l && b == false; i++){
            if (dictionary[i].equals(input)){
                return true;
            }
        }
        return false;
    }   // method checks if a word matches a list of words
}
