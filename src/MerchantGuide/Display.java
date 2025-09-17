package MerchantGuide;

import java.util.ArrayList;
import java.util.List;

import static MerchantGuide.InputAndProcess.NO_IDEA;

public class Display {

    public static List<String> inputs = new ArrayList<>();
    public static final List<String> outputs = new ArrayList<>();

    public static final String HOW_MUCH_IS = "HOW MUCH IS";
    public static final String HOW_MANY_CREDITS_IS = "HOW MANY CREDITS IS";
    public static final String IS = " IS ";
    public static final String CREDITS = " CREDITS ";

    public static void process() {
        for (int i = 0; i < inputs.size(); i++) {
            StringBuffer sb = new StringBuffer();

            String question = inputs.get(i);
            String answer = outputs.get(i);

            if (answer.contains(NO_IDEA) || Double.valueOf(answer).intValue() == -1) {
                sb.append(NO_IDEA);
            } else {
                if (question.contains(HOW_MANY_CREDITS_IS)) {
                    sb.append(question.substring(HOW_MANY_CREDITS_IS.length(), (question.length() - 1)).trim());
                    sb.append(IS);
                    sb.append(Double.valueOf(answer).intValue());
                    sb.append(CREDITS);
                } else if (question.contains(HOW_MUCH_IS)) {
                    sb.append(question.substring(HOW_MUCH_IS.length(), (question.length() - 1)).trim());
                    sb.append(IS);
                    sb.append(Double.valueOf(answer).intValue());
                } else {
                    sb.append(NO_IDEA);
                }
            }
            System.out.println(sb.toString());
        }
    }
}
