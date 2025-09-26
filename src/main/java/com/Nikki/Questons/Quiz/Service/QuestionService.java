package com.Nikki.Questons.Quiz.Service;

import com.Nikki.Questons.Quiz.DAO.QuestionDao;
import com.Nikki.Questons.Quiz.Model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service 
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try {
            return new ResponseEntity<>(questionDao.findByCategory(category), HttpStatus.OK);
        }
       catch (Exception e){
            e.printStackTrace();{
           return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
       }
        }
    }

    public ResponseEntity<String> addQuestion(Question question) {
        try {
            if (question.getQuestionTitle() == null || question.getQuestionTitle().isBlank()) {
                return new ResponseEntity<>(
                        "Invalid data: Question title cannot be null or blank",
                        HttpStatus.BAD_REQUEST);
            }

            Optional<Question> existing = questionDao.findByQuestionTitle(question.getQuestionTitle());
            if (existing.isPresent()) {
                return new ResponseEntity<>(
                        "Question already exists with title: " + question.getQuestionTitle(),
                        HttpStatus.CONFLICT);
            }

            questionDao.save(question);

            return new ResponseEntity<>(
                    "Question added successfully: " + question.getQuestionTitle(),
                    HttpStatus.CREATED);

        } catch (Exception e) {
            return new ResponseEntity<>(
                    "Something went wrong: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
