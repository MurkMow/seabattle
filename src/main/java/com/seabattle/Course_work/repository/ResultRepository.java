package com.seabattle.Course_work.repository;

import com.seabattle.Course_work.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {
    List<Result> findByWinnerOrLoser(String winner, String loser);
}
