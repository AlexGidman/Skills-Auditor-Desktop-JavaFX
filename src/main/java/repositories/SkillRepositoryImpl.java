package repositories;

import domain.Skill;
import domain.utility.Validator;
import exceptions.EntryAlreadyExistsException;
import globals.interfaces.DataProvider;
import repositories.interfaces.SkillRepository;

import java.util.List;

public class SkillRepositoryImpl implements SkillRepository {
    private final DataProvider IN_MEMORY_DATABASE;

    public SkillRepositoryImpl(DataProvider dataProviderImpl) {
        Validator.isNull(dataProviderImpl, "Data provider must not be null");
        this.IN_MEMORY_DATABASE = dataProviderImpl;
    }

    @Override
    public List<Skill> getAll() {
        return IN_MEMORY_DATABASE.getSkills();
    }

    @Override
    public void add(Skill skill) throws EntryAlreadyExistsException {
        Validator.isNull(skill, "Skill must not be null");
        checkIfAlreadyExists(skill);
        getAll().add(skill);
    }

    @Override
    public void edit(Skill skillToBeEdited) throws EntryAlreadyExistsException {
        Validator.isNull(skillToBeEdited, "Skill must not be null");
        for (Skill s : getAll()) {
            if (s.getId().equals(skillToBeEdited.getId())) {
                if (hasDifferentDescriptionOrCategory(skillToBeEdited, s)) {
                    checkIfAlreadyExists(skillToBeEdited);
                }
                s.setDescription(skillToBeEdited.getDescription());
                s.setCategory(skillToBeEdited.getCategory());
            }
        }
    }

    private void checkIfAlreadyExists(Skill skill) throws EntryAlreadyExistsException {
        if (getAll().contains(skill)) {
            throw new EntryAlreadyExistsException("Skill already exists");
        }
    }

    private boolean hasDifferentDescriptionOrCategory(Skill skill1, Skill skill2) {
        if (!skill1.getDescription().equals(skill2.getDescription()) || !skill1.getCategory().equals(skill2.getCategory())) {
            return true;
        }
        return false;
    }
}
