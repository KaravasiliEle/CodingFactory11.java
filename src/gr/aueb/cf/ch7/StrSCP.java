package gr.aueb.cf.ch7;

/**
 * SCP (String Constant Pool) is a special memory area in the heap share
 * string literals are stared.
 */
public class StrSCP {

    public static void main(String[] args) {
        String s1 = "Coding Factory";
        String s2 = "Coding Factory";

        s2 = "Coding Factory";  //no side effect for s1, because stings are immutable.
    }
}
