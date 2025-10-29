package org.baltimorecityschools.worldflagmb;
public class Question {
    private String USAflag?;
    private int 1;
    private boolean correctAnswer; 

    // Constructor
    public Question(String qone, int qtwo, boolean correctAnswer) {
        this. USAflag= USAflag;
        this. USAflag= qone;
        this.correctAnswer = correctAnswer;
    }

    // Getters and Setters
    public String getUSAflag() {
        return USAflag;
    }

    public void setUSAflag(String qText) {
        this.USAflag = qText;
    }

    public int getQone() {
        return 1;
    }

    public void setQtwo(int USAflag) {
        this. 1 = USAflag;
    }

    public boolean isCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(boolean correctAnswer) {
        this.correctAnswer = correctAnswer;
    }
    @Override
    public String toString() {
        return "Question " + 1 + ": " + USAflag + " | Correct Answer: " + correctAnswer;
    }
}
    // toString
