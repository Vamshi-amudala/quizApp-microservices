package com.example.service;

import com.example.controller.QuestionController;
import com.example.entity.Question;
import com.example.entity.QuestionWrapper;
import com.example.entity.Response;
import com.example.repository.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {



	@Autowired
	QuestionRepo questionRepo;

	public List<Question> getAllQuestions() {
//        return getAllQuestions();
		return questionRepo.findAll();
	}

	public List<Question> selectedQuestions(String difficultyLevel) {
		return questionRepo.findByDifficultyLevel(difficultyLevel);
	}

	public List<Question> getQuestionsByCategory(String category) {
		return questionRepo.findByCategory(category);
	}

	public String addQuestion(Question question) {
		questionRepo.save(question);
		return "question added";
	}

	public String updateQuestion(Question question) {
		if (questionRepo.existsById(question.getId())) {
			questionRepo.save(question);
			return "Question updated";
		} else {
			return "Question with ID " + question.getId() + " not found";
		}
	}

	public String deleteQuestion(int id) {
		if (!questionRepo.existsById(id)) {
			return "Question with ID " + id + " not found";
		}
		questionRepo.deleteById(id);
		return "Question with ID " + id + " deleted successfully";
	}

	public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, Integer numQuestions) {

		List<Integer> questions = questionRepo.findRandomQuestionByCategory(categoryName, numQuestions);

		return new ResponseEntity<>(questions, HttpStatus.OK);
	}

	public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {

		List<QuestionWrapper> questionsWrapper = new ArrayList<>();

		List<Question> questions = new ArrayList<>();

		for (Integer id : questionIds) {
			questions.add(questionRepo.findById(id).get());
		}

		for (Question question : questions) {
			QuestionWrapper wrapper = new QuestionWrapper();

			wrapper.setId(question.getId());
			wrapper.setQuestionTitle(question.getQuestionTitle());
			wrapper.setOption1(question.getOption1());
			wrapper.setOption2(question.getOption2());
			wrapper.setOption3(question.getOption3());
			wrapper.setOption4(question.getOption4());

			questionsWrapper.add(wrapper);
		}

		return new ResponseEntity<>(questionsWrapper, HttpStatus.OK);

	}

	public ResponseEntity<Integer> getScore(List<Response> responses) {

		int right = 0;

		for (Response response : responses) {
			Question question = questionRepo.findById(response.getId()).get();

			if (response.getResponse().equals(question.getRightAnswer()))
				right++;
		}

		return new ResponseEntity<>(right, HttpStatus.OK);
	}

}
