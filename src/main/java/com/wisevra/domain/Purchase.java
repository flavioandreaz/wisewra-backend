package com.wisevra.domain;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;
import java.time.LocalDateTime;

@Data
@Table("purchase")
public class Purchase {
    @Id
    private String id;

    @Column("user_id")
    private String userId;

    @Column("course_id")
    private String courseId;

    @Column("amount")
    private Double amount;

    @Column("purchase_date")
    private LocalDateTime purchaseDate;
}
