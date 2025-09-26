package com.Nikki.Questons.Quiz.DAO;

import com.Nikki.Questons.Quiz.Model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@EnableJpaRepositories
public interface QuestionDao extends JpaRepository<Question,Integer> {

    List<Question> findByCategory(String category);


    Optional<Question> findByQuestionTitle(String questionTitle);

    @Query(value = "SELECT * FROM question q WHERE q.category=:category ORDER BY RAND() LIMIT :numQ" ,nativeQuery = true)
    List<Question> findRandomQuestionsByCategory(String category, int numQ);
}
