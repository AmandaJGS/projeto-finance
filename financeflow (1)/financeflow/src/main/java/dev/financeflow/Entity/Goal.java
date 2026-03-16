package dev.financeflow.Entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tb_goal")
public class Goal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(precision = 19, scale = 2)
    private BigDecimal targetValue;
    @Column(precision = 19, scale = 2)
    private BigDecimal currentValue;
    private LocalDate deadline;

    @ManyToOne
    private User user;

    public Goal(){}

    public Goal(String name, BigDecimal targetValue, BigDecimal currentValue, LocalDate deadline) {
        this.name = name;
        this.targetValue = targetValue;
        this.currentValue = currentValue;
        this.deadline = deadline;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getTargetValue() {
        return targetValue;
    }

    public void setTargetValue(BigDecimal targetValue) {
        this.targetValue = targetValue;
    }

    public BigDecimal getCurrentValue() {
        return currentValue;
    }

    public void setCurrentValue(BigDecimal currentValue) {
        this.currentValue = currentValue;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }
}
