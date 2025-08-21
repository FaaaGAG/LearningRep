package shitposting.ever.regexp;

public class RegexpFirstApp {
    public static void main(String[] args) {
        String a = "-21";
        String b = "+21";
        String c = "21";
        System.out.println(a.matches("(-|\\+)?\\d+"));
        //System.out.println(b.matches());
        //System.out.println(c.matches());
        String d = "gasd12321";
        System.out.println(d.matches("[a-zA-Z]+\\d+"));
        String e = "a1";
        String f = "b2";
        System.out.println(e.matches("[^a]+\\d+"));
        System.out.println(f.matches("[^a]+\\d+"));
    }
}
