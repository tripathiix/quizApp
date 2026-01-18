package com.example.demo.service;

import com.example.demo.entity.Question;
import com.example.demo.repository.QuestionDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {
    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<Question>> getAllQuestions() {
         //questionDao.getallQuestions(); -> this will not be present in the JPA repository, hence we use .findAll() method, this will give us the list of all the questiosn
//        return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK); but it needs to be exception handleled
        try{
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
//        return questionDao.findByCategory(category);
        try{
            return new ResponseEntity<>( questionDao.findByCategory(category), HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
        }
    }


    public String addQuestionToDatabase(Question question) {
        questionDao.save(question);
        return "SUCCESS";
    }

    public void deleteQuestionNo(Question question) {
        questionDao.delete(question);
//        questionDao.d
    }
}
