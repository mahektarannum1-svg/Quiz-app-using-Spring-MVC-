package com.spring_mvc.quiz_app.service;

import com.spring_mvc.quiz_app.model.Question;
import org.springframework.stereotype.Service;

    
import java.util.*;

@Service
public class QuestionsService {
    private Map<Integer, Question> questions = new HashMap<>();

    public QuestionsService() {
        ArrayList<String> options = new ArrayList<>(Arrays.asList("Java", "Python", "C++", "C"));
        questions.put(1, new Question(1, "Which language runs on JVM?", options, "Java"));
    }

    public List<Question> loadQuizzes() {
        return new ArrayList<>(questions.values());
    }

    public void addQuiz(Question question) {
        questions.put(question.getId(), question);
    }

    public void editQuiz(Question question) {
        questions.put(question.getId(), question);
    }

    public void deleteQuiz(int id) {
        questions.remove(id);
    }
}


