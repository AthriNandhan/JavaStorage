import java.io.*;

import java.util.*;





public class roughwork {
    public static void main(String[] args) throws IOException {
       String text = "This shit isnt working man please send help";
       String target = "man";
       int i = text.indexOf(target);
       if(i>1) {
        System.out.println(text.substring(i, i+ target.length()));
       } else {
        System.out.println("fuck you");
       }
    
    }
}
