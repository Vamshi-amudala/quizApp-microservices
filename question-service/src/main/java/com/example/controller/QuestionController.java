package com.example.controller;

import com.example.entity.Question;
import com.example.entity.QuestionWrapper;
import com.example.entity.Response;
import com.example.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

	@Autowired
	QuestionService questionService;

	@Autowired
	Environment environment;

	@GetMapping("allQuestions")
	public ResponseEntity<List<Question>> getAllQuestion() {
		try {
			return new ResponseEntity<>(questionService.getAllQuestions(), HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
	}

	@GetMapping("/byDiff/{difficultyLevel}")
	public ResponseEntity<List<Question>> selected(@PathVariable String difficultyLevel) {
		return new ResponseEntity<>(questionService.selectedQuestions(difficultyLevel), HttpStatus.OK);
	}

	@GetMapping("/Category/{category}")
	public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category) {
		return new ResponseEntity<>(questionService.getQuestionsByCategory(category), HttpStatus.OK);
	}

	@PostMapping("add")
	public ResponseEntity<String> addQuestion(@RequestBody Question question) {
		questionService.addQuestion(question);
		return new ResponseEntity<>("Successfully added", HttpStatus.CREATED);
	}

	@PutMapping("update")
	public ResponseEntity<String> updateQuestion(@RequestBody Question question) {
		String result = questionService.updateQuestion(question);
		return new ResponseEntity<>(result, HttpStatus.ACCEPTED);
	}

	@DeleteMapping("delete/{id}")
	public ResponseEntity<String> delete(@PathVariable int id) {
		String result = questionService.deleteQuestion(id);

		if (result.contains("not found")) {
			return new ResponseEntity<>(result, HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(result, HttpStatus.OK);
	}

	@GetMapping("generate")
	public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String categoryName,
			@RequestParam Integer numQuestions) {

		return questionService.getQuestionsForQuiz(categoryName, numQuestions);
	}

	@PostMapping("getQuestions")
	public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds) {
		System.out.println(environment.getProperty("local.server.port"));
		return questionService.getQuestionsFromId(questionIds);
	}

	@PostMapping("getScore")
	public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses) {

		return questionService.getScore(responses);
	}
}
