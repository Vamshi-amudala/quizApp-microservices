package com.example.repository;

import com.example.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {

//    @Query("SELECT q FROM Question q WHERE q.difficultyLevel = :level")
//    List<Question> getQuestionsByDifficulty(@Param("level") String difficultyLevel);

    List<Question> findByDifficultyLevel(String difficultyLevel);
    List<Question> findByCategory(String category);


    @Query(
            value = "SELECT q.id FROM question q WHERE q.category = :category ORDER BY RAND() LIMIT :numQ" ,  nativeQuery = true
    )
    List<Integer> findRandomQuestionByCategory(
            @Param("category") String category,
            @Param("numQ") Integer numQ
    );
    

}
