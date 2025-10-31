package game.api;

import java.util.List;

public class TriviaQuestion {
    private final String question;
    private final List<String> options;
    private final String correctAnswer;

    public TriviaQuestion(String question, List<String> options,
                          String correct) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correct;
    }

    public String getQuestion() {
        return question;
    }

    public List<String> getOptions() {
        return options;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }
}
