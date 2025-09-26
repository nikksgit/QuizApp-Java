package com.Nikki.Questons.Quiz.DAO;

import com.Nikki.Questons.Quiz.Model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizDAO extends JpaRepository <Quiz, Integer>{ }
