package dev.financeflow.Entity;

import dev.financeflow.Enum.CategoryType;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "tb_category")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Enumerated(EnumType.STRING)
    private CategoryType type;

    @ManyToOne
    private User user;

    @OneToMany
    private List<Transaction> transaction;

    public Category(){}

    public Category(String name, CategoryType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CategoryType getType() {
        return type;
    }
}
