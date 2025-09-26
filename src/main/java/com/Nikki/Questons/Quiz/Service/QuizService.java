package com.Nikki.Questons.Quiz.Service;
import com.Nikki.Questons.Quiz.DAO.QuestionDao;
import com.Nikki.Questons.Quiz.DAO.QuizDAO;
import com.Nikki.Questons.Quiz.Model.Question;
import com.Nikki.Questons.Quiz.Model.QuestionWrapper;
import com.Nikki.Questons.Quiz.Model.Quiz;
import com.Nikki.Questons.Quiz.Model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    QuizDAO quizDAO;

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        List<Question> questions = questionDao.findRandomQuestionsByCategory(category, numQ);

        Quiz quiz = new Quiz();

        quiz.setTitle(title);
        quiz.setQuestion(questions);

        quizDAO.save(quiz);

        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(Integer id) {
        Optional<Quiz> quiz = quizDAO.findById(id);
        List<Question> questionsFromDb = quiz.get().getQuestion();
        List<QuestionWrapper> questionsForUser = new ArrayList<>();

        for (Question q : questionsFromDb){
            QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestionTitle(), q.getOption1(),q.getOption2(), q.getOption3(),q.getOption4());
            questionsForUser.add(qw);
        }
        return new ResponseEntity<>(questionsForUser, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        Quiz quiz = quizDAO.findById(id).get();
        List<Question> questions = quiz.getQuestion();
        int right = 0;
        int i = 0;

        for (Response response : responses){
            if (response.getResponse().equals(questions.get(i).getRightAnswer()))

                right++;

            i++;
        }
        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
