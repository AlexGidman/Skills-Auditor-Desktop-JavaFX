package domain;

import domain.utility.Validator;

import java.util.Objects;
import java.util.UUID;

public class Category {
    private final int MAX_DESCRIPTION_LENGTH = 50;
    private UUID id;
    private String description;

    public Category(UUID id, String description) throws IllegalArgumentException {
        setId(id);
        setDescription(description);
    }

    public UUID getId() {
        return this.id;
    }

    private void setId(UUID id) throws IllegalArgumentException {
        Validator.isNull(id, "Category id cannot be null");
        this.id = id;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) throws IllegalArgumentException {
        Validator.isNull(description, "Category description must not be null");
        Validator.isBlank(description, "Category description must not be blank");
        Validator.isOverCharacterLimit(description, MAX_DESCRIPTION_LENGTH, String.format(
                "Category description must not be more than %d characters",
                MAX_DESCRIPTION_LENGTH));
        this.description = description;
    }

    @Override
    public String toString() {
        return String.format("%s", this.description);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Category)) return false;
        Category category = (Category) o;
        return Objects.equals(this.description, category.description);
    }
}
