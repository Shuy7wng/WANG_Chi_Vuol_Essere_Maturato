import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class APIQuestion {
    public String question;
    public String categoty;
    public String correct_Answer;
    public String difficulty;
    public String[] incorrect_Answer;

    public Map<Character, String> answersList = new LinkedHashMap<>();


}
