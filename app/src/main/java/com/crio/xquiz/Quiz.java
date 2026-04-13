package com.crio.xquiz;
 
import java.io.ByteArrayOutputStream;
import java.util.*;

public class Quiz {
    private String quizName;
    private List<Question> questions;
    private int finalScore;

    public Quiz(String quizName) {
        if (quizName == null || quizName.isEmpty()) {
            System.out.println("Quiz Name cannot be null or empty!");
            // this.quizName = "Default Quiz"; // Default value to avoid null
        } else {
            this.quizName = quizName;
        this.questions = new ArrayList<>();
        this.finalScore = 0;
        }
    }

    public void attemptQuiz() {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < questions.size(); ++i) {
            questions.get(i).display();
            int opt = sc.nextInt();
            if (opt < 1 || opt > questions.get(i).getChoices().size()) {
                System.out.println("Please choose a number between 1 and " + questions.get(i).getChoices().size());
                i--; // Repeat the question
            } else if (questions.get(i).checkAnswer(questions.get(i).getChoices().get(opt - 1))) {
                finalScore++;
            }
        }
        sc.close();
    }

    public void revealAnswerKey() {
        for(int i=0;i<this.questions.size();i++)
        {
            System.out.println("Question no. " + (i+1) + " : " + questions.get(i).getQuestionText() +
                    "\nAnswer no. " + (i+1) + " : " + questions.get(i).getAnswer());
    }
    }

    public void addQuestion(Question q1) {
        if(q1 == null) {
            System.out.println("Question cannot be null!");
        }
        else
        {
            this.questions.add(q1);
        }
    }

    public int getFinalScore() {
        return finalScore;
    }

    // New method to return the quiz name
    public String getQuizName() {
        return quizName;
    }

    // New method to return the list of questions
    public List<Question> getQuestions() {
        return questions;
    }
}



