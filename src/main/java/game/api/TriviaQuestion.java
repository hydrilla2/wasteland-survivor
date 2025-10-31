package game.api;

import java.util.List;

/**
 * This class represents a single trivia question fetched
 * from the <a href="https://opentdb.com/">Open Trivia DB API</a>.
 *
 * @author Hng Wei En
 * @version 1.0
 * @since 2025-10-29
 */
public class TriviaQuestion {
    /**
     * The question text to be displayed to the player.
     */
    private final String question;

    /**
     * The list of possible answer options (includes the correct one).
     */
    private final List<String> options;

    /**
     * The correct answer for the question.
     */
    private final String correctAnswer;

    /**
     * Constructs a new {@code TriviaQuestion} with the given text,
     * answer options, and correct answer.
     *
     * @param question  the text of the trivia question
     * @param options   the list of possible answers (must not be {@code null})
     * @param correct   the correct answer string
     */
    public TriviaQuestion(String question, List<String> options,
                          String correct) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correct;
    }

    /**
     * Returns the text of the trivia question.
     *
     * @return  the question text
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Returns all possible answer options for the question.
     *
     * @return an unmodifiable list of answer options
     */
    public List<String> getOptions() {
        return options;
    }

    /**
     * Returns the correct answer for this trivia question.
     *
     * @return  the correct answer as a {@code String}
     */
    public String getCorrectAnswer() {
        return correctAnswer;
    }
}
