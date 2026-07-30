package domain;

import domain.utility.Validator;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public class StaffSkill {
    private final int NOTES_CHARACTER_LIMIT = 120;
    private UUID id;
    private Skill skill;
    private SkillLevel level;
    private String notes;
    private Optional<LocalDate> expiryDate;

    public StaffSkill(UUID id, Skill skill, SkillLevel level, String notes,
                      Optional<LocalDate> expiryDate) {
        setId(id);
        setSkill(skill);
        setLevel(level);
        setNotes(notes);
        setExpiryDate(expiryDate);
    }

    public StaffSkill(UUID id, Skill skill, SkillLevel level, String notes) {
        this(id, skill, level, notes, Optional.empty());
    }

    public UUID getId() {
        return id;
    }

    private void setId(UUID id) {
        Validator.isNull(id, "Staff skill id must not be null");
        this.id = id;
    }

    public Skill getSkill() {
        return this.skill;
    }

    private void setSkill(Skill skill) {
        Validator.isNull(skill, "Staff skill must not be null");
        this.skill = skill;
    }

    public SkillLevel getLevel() {
        return this.level;
    }

    public void setLevel(SkillLevel level) {
        Validator.isNull(level, "Staff skill level must not be null");
        this.level = level;
    }

    public String getNotes() {
        return this.notes;
    }

    public void setNotes(String notes) {
        Validator.isNull(notes, "Staff skill notes must not be null");
        Validator.isBlank(notes, "Staff skill notes must not be blank");
        Validator.isOverCharacterLimit(notes, NOTES_CHARACTER_LIMIT,
                String.format("Staff skill notes must be less than %d characters",
                        NOTES_CHARACTER_LIMIT));
        this.notes = notes;
    }

    public Optional<LocalDate> getExpiryDate() {
        return this.expiryDate;
    }

    private void setExpiryDate(Optional<LocalDate> expiryDate) {
        Validator.isNull(expiryDate, "Expiry date must not be null");
        this.expiryDate = expiryDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StaffSkill)) return false;
        StaffSkill staffSkill = (StaffSkill) o;
        return Objects.equals(this.skill, staffSkill.skill);
    }

    @Override
    public String toString() {
        return this.skill.toString();
    }

}
