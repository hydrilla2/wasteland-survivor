package game.api;

import org.json.JSONArray;
import org.json.JSONObject;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * The {@code TriviaParser} class is responsible for converting raw JSON data retrieved
 * from the Open Trivia DB API into structured {@link TriviaQuestion} objects.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-31
 */
public class TriviaParser implements DataParser<TriviaQuestion>{
    /**
     * Parses the API response {@link JSONObject} into a list of {@link TriviaQuestion} objects.
     *
     * @param root  the root {@link JSONObject} returned by the Open Trivia DB API
     * @return  a list of parsed {@link TriviaQuestion} objects
     */
    public List<TriviaQuestion> parseData(JSONObject root) {
        List<TriviaQuestion> list = new ArrayList<>();
        JSONArray results = root.getJSONArray("results");

        for (int i = 0; i < results.length(); i++) {
            JSONObject q = results.getJSONObject(i);
            String question = decode(q.getString("question"));
            String correct = decode(q.getString("correct_answer"));
            JSONArray incorrect = q.getJSONArray("incorrect_answers");

            List<String> options = new ArrayList<>();
            options.add(correct);
            for (int j = 0; j < incorrect.length(); j++)
                options.add(decode(incorrect.getString(j)));
            Collections.shuffle(options);
            list.add(new TriviaQuestion(question, options, correct));
        }

        return list;
    }

    /**
     * Decodes a string that uses RFC 3986 URL encoding, converting encoded
     * symbols (e.g., {@code %27}) back to readable text.
     *
     * @param s the encoded string to decode
     * @return  the decoded string
     */
    private String decode(String s) {
        return URLDecoder.decode(s, StandardCharsets.UTF_8);
    }
}
