package com.spring_mvc.quiz_app.Controller;


import com.spring_mvc.quiz_app.model.Question;
import com.spring_mvc.quiz_app.service.QuestionsService;
import com.spring_mvc.quiz_app.service.QuizUserDetailsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class QuizController {
    private final QuizUserDetailsService userService;
    private final QuestionsService questionsService;

    public QuizController(QuizUserDetailsService userService, QuestionsService questionsService) {
        this.userService = userService;
        this.questionsService = questionsService;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "registration";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String username,
                               @RequestParam String email,
                               @RequestParam String password,
                               @RequestParam String role) {
        userService.registerUser(username, email, password, role);
        return "redirect:/login";
    }

    @GetMapping("/quizlist")
    public String quizList(Model model) {
        model.addAttribute("questions", questionsService.loadQuizzes());
        return "quizlist";
    }

    @GetMapping("/addquiz")
    public String addQuizPage() {
        return "addquiz";
    }

    @PostMapping("/addquiz")
    public String addQuiz(@RequestParam int id,
                          @RequestParam String questionText,
                          @RequestParam List<String> options,
                          @RequestParam String correctAnswer) {
        questionsService.addQuiz(new Question(id, questionText, new ArrayList<>(options), correctAnswer));
        return "redirect:/quizlist";
    }

    @GetMapping("/editquiz")
    public String editQuizPage() {
        return "editquiz";
    }

    @PutMapping("/editquiz")
    public String editQuiz(@ModelAttribute Question question) {
        questionsService.editQuiz(question);
        return "redirect:/quizlist";
    }

    @DeleteMapping("/deletequiz/{id}")
    public String deleteQuiz(@PathVariable int id) {
        questionsService.deleteQuiz(id);
        return "redirect:/quizlist";
    }

    @GetMapping("/quiz")
    public String quizPage(Model model) {
        model.addAttribute("questions", questionsService.loadQuizzes());
        return "quiz";
    }

    @PostMapping("/submit")
    public String submitQuiz() {
        return "result";
    }

    @GetMapping("/result")
    public String resultPage() {
        return "result";
    }
}
