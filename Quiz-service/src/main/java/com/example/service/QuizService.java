package com.example.service;

import com.example.entity.QuestionWrapper;
import com.example.entity.Quiz;
import com.example.entity.Response;
import com.example.feign.QuizInterface;
import com.example.repository.QuizRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class QuizService {
    @Autowired
    QuizRepo quizRepo;

    @Autowired
    QuizInterface quizInterface;

    public ResponseEntity<String> createQuiz (String category, int numQ, String title){

        List<Integer> questions = quizInterface.getQuestionsForQuiz(category, numQ).getBody();

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionsIds(questions);
        quizRepo.save(quiz);


        return  new ResponseEntity<>("Created a quiz", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
      Quiz quiz =  quizRepo.findById(id).get();
      List<Integer>  questionsIds = quiz.getQuestionsIds();
      ResponseEntity<List<QuestionWrapper>> quesions =  quizInterface.getQuestionsFromId(questionsIds);
      return quesions;
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
       ResponseEntity<Integer> score =  quizInterface.getScore(responses);

        return score;
    }
}
