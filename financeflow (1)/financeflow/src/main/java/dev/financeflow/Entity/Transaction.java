package dev.financeflow.Entity;

import dev.financeflow.Enum.CategoryType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tb_transation")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column( precision = 19, scale = 2)
    private BigDecimal transactionValue;
    private String description;
    @Enumerated(EnumType.STRING)
    private CategoryType type;
    private LocalDate transactionDate;

    @ManyToOne
    private Category category;

    @ManyToOne
    private User user;

    public Transaction(BigDecimal transactionValue, String description, CategoryType type, LocalDate transactionDate, Category category, User user) {
        this.transactionValue = transactionValue;
        this.description = description;
        this.type = type;
        this.transactionDate = transactionDate;
        this.category = category;
        this.user = user;
    }

    public BigDecimal getTransactionValue() {
        return transactionValue;
    }

    public void setTransactionValue(BigDecimal transactionValue) {
        this.transactionValue = transactionValue;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public CategoryType getType() {
        return type;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }
}
