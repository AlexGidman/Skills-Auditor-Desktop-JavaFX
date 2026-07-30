package domain;

import domain.utility.Validator;

import java.util.Objects;
import java.util.UUID;

public class Skill {
    private static final int MAX_DESCRIPION_LENGTH = 50;
    private UUID id;
    private String description;
    private Category category;

    public Skill(UUID id, String description, Category category) {
        setId(id);
        setDescription(description);
        setCategory(category);
    }

    public UUID getId() {
        return id;
    }

    private void setId(UUID id) throws IllegalArgumentException {
        Validator.isNull(id, "Skill id must not be null");
        this.id = id;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) throws IllegalArgumentException {
        Validator.isNull(description, "Skill description must not be null");
        Validator.isBlank(description, "Skill description must not be blank");
        Validator.isOverCharacterLimit(description, MAX_DESCRIPION_LENGTH, String.format("Skill " +
                "description must not exceed %d characters", MAX_DESCRIPION_LENGTH));
        this.description = description;
    }

    public Category getCategory() {
        return this.category;
    }

    public void setCategory(Category category) throws IllegalArgumentException {
        Validator.isNull(category, "Skill category must not be null");
        this.category = category;
    }

    @Override
    public String toString() {
        return String.format("%s - %s", this.description, this.category);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Skill)) return false;
        Skill skill = (Skill) o;
        return Objects.equals(this.description, skill.description) && Objects.equals(this.category,
                skill.category);
    }

}
