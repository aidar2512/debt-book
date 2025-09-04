package kg.mega.debtbook.models;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Entity
@Table(name = "debts")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Debt {

    @Id
    @GeneratedValue
    Long id;
    double amount;
    LocalDateTime borrowTime;
    double remainingAmount;

    @ManyToOne
    @JoinColumn(name = "lender_id", nullable = false)
    Person lender;

    @ManyToOne
    @JoinColumn(name = "borrower_id", nullable = false)
    Person borrower;

}
