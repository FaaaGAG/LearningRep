package shitposting.ever.regexp;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatternAndMatcher {
    public static void main(String[] args) {
        String text = "Hellsdfodsfweo dfkldsf adkjasladad\n"+
                "sdfjksdfl;ddlaasd;lal sad zxc@mail.ru dasd saygex@gmail.com";
        Pattern pattern = Pattern.compile("(\\w+)@(gmail|mail)\\.(com|ru)"); //конструктор приватный
        Matcher matcher = pattern.matcher(text);
        while(matcher.find()){
            System.out.println(matcher.group(1));
        }
    }
}
