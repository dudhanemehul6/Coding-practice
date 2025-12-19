package Overloading;

public class FunctionOver {

//    public void myFunc(String name) {
//
//    }

    public String myFunc(String name) {
       return name;
    }

    public Integer myFunc(Integer name) {
        return name;
    }

    String add(String a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        String c = new FunctionOver().myFunc("12");

        String d = new FunctionOver().add("12", 1);
        System.out.println(c);
        System.out.println(d);

        String s1 = "abc";
        String s2 = "abc";
        System.out.println(s1 == s2); // true
        System.out.println(s1.equals(s2)); // true

        String s3 = new String("hello");
        String s4 = "hello";

        System.out.println(s3 == s4);      // false (different memory locations)
        System.out.println(s3.equals(s4)); // true

        String s5 = new String("hello");
        String s6 = new String("hello");

        System.out.println(s5 == s6);      // false
        System.out.println(s5.equals(s6)); // true

    }
}
