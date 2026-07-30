package useCases;

import domain.Skill;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import repositories.SkillRepositoryImpl;
import repositories.interfaces.SkillRepository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.when;

@DisplayName("GetAllSkills")
public class GetAllSkillsTests {
    static SkillRepository skillRepository;
    static List<Skill> skills;


    @BeforeAll
    static void setup() {
        Skill TEST_SKILL_1 = Mockito.mock(Skill.class);
        Skill TEST_SKILL_2 = Mockito.mock(Skill.class);
        skills = new ArrayList<>(Arrays.asList(TEST_SKILL_1, TEST_SKILL_2));
        skillRepository = Mockito.mock(SkillRepositoryImpl.class);
        when(skillRepository.getAll()).thenReturn(skills);
    }


    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(GetAllSkills.class, new GetAllSkills(skillRepository));
    }

    @Test
    @DisplayName("returns list of skills when execute called")
    void test02() {
        GetAllSkills getAllSkills = new GetAllSkills(skillRepository);
        assertArrayEquals(skills.toArray(), (Skill[]) getAllSkills.execute());
    }

}