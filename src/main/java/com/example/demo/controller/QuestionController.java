package com.example.demo.controller;

import com.example.demo.entity.Question;
import com.example.demo.service.QuestionService;
import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {
    @Autowired
    QuestionService questionService;// = new QuestionService();
    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions(){
//        return questionService.getAllQuestions(); // the actual data is returned, but now for the response with status code we will have next line
//        return new ResponseEntity<>(questionService.getAllQuestions(), HttpStatus.OK);// but doing it in the service layer would be better since there is where the logic sits
        return questionService.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getQuestionByCategory(@PathVariable String category){
        return questionService.getQuestionsByCategory(category);
    }

    @PostMapping("add")
    public String addQuestionToDatabase(@RequestBody Question question){

        return questionService.addQuestionToDatabase(question);
    }

    //TODO: delete mapping
    @DeleteMapping("deleteQuestionNo")
    public String deleteQuestionFromDatabase(@RequestBody Question question){
        questionService.deleteQuestionNo(question);
        return "SUCCESSFULLY DELETED THE QUESTION";
    }
}
