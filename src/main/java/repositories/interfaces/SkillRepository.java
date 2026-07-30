package repositories.interfaces;

import domain.Skill;

public interface SkillRepository extends GetAllDomainObjects<Skill>,
        AddDomainObject<Skill>, EditDomainObject<Skill> {
}
