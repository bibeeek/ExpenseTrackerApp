package com.bibek.expencetracker.Repository;

import com.bibek.expencetracker.Entity.Expence;
import com.bibek.expencetracker.Entity.User;
import com.bibek.expencetracker.ExpenseCategory.ExpenseCategory;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ExpenseRepository extends MongoRepository<Expence, ObjectId> {

    List<Expence> findByUserId(ObjectId userId,Sort sort);

    List<Expence> findByUserIdAndCategory(ObjectId userId, ExpenseCategory category, Sort sort);

    List<Expence> findByUserIdAndDateAfter(ObjectId userId,LocalDateTime start,Sort sort);

    List<Expence> findByUserIdAndCategoryAndDateAfter(ObjectId userId,ExpenseCategory category,LocalDateTime start,Sort sort);

    List<Expence> findByUserIdAndDateBetween(ObjectId userId, LocalDateTime start,LocalDateTime end,Sort sort);

    List<Expence> findByUserIdAndCategoryAndDateBetween(ObjectId userId, ExpenseCategory category, LocalDateTime start, LocalDateTime end, Sort sort);

    Optional<Expence> findByIdAndUserId(ObjectId id, ObjectId userId);

    long deleteByIdAndUserId(ObjectId id,ObjectId userId);



}
