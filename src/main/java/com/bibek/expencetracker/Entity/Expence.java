package com.bibek.expencetracker.Entity;

import com.bibek.expencetracker.ExpenseCategory.ExpenseCategory;
import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.core.parameters.P;

import java.time.LocalDateTime;
import java.util.Date;

@Document(collection = "expense")
@Data
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Expence {

    @Id
    private ObjectId id;

    private ObjectId userId;


    private double amount;

    private ExpenseCategory category;

    private String description;

    private LocalDateTime createdAt;

    private LocalDateTime date;










}
