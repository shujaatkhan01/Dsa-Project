import java.awt.Color;
import java.util.HashMap;

public class KeywordColors {

    public static HashMap<String, Color> getKeywords() {

        HashMap<String, Color> map =
                new HashMap<>();

        map.put("public", Color.BLUE);
        map.put("class", Color.BLUE);
        map.put("static", Color.BLUE);
        map.put("void", Color.BLUE);
        map.put("int", Color.MAGENTA);
        map.put("String", Color.MAGENTA);
        map.put("if", Color.RED);
        map.put("else", Color.RED);

        return map;
    }
}