package globals;

import domain.Category;
import domain.Skill;
import useCases.utility.UUIDGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

@DisplayName("SkillPopulator")
public class SkillPopulatorTests {

    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(SkillPopulator.class, new SkillPopulator());
    }

    @Test
    @DisplayName("returns list of 4 skills when populateSkills called")
    void test02() {
        List<Category> categories = new ArrayList<>();
        categories.add(Mockito.mock(Category.class));
        categories.add(Mockito.mock(Category.class));
        categories.add(Mockito.mock(Category.class));
        categories.add(Mockito.mock(Category.class));
        try (MockedConstruction<Skill> mockSkill = Mockito.mockConstruction(Skill.class)) {
            try (MockedStatic<UUIDGenerator> mockUUIDGenerator = Mockito.mockStatic(UUIDGenerator.class)) {
                mockUUIDGenerator.when(() -> UUIDGenerator.generate()).thenReturn(UUID.fromString("0000-00-00-00-000000"));
                assertEquals(4, SkillPopulator.populateSkills(categories).size());
            }
        }
    }

    @Test
    @DisplayName("returns skills with correct descriptions when populateSkills called")
    void test03() {
        List<Category> categories = new ArrayList<>();
        categories.add(Mockito.mock(Category.class));
        categories.add(Mockito.mock(Category.class));
        categories.add(Mockito.mock(Category.class));
        categories.add(Mockito.mock(Category.class));
        try (MockedStatic<UUIDGenerator> mockUUIDGenerator = Mockito.mockStatic(UUIDGenerator.class)) {
            mockUUIDGenerator.when(() -> UUIDGenerator.generate()).thenReturn(UUID.fromString("0000-00-00-00-000000"));
            List<Skill> skillList = SkillPopulator.populateSkills(categories);
            assertEquals("Word", skillList.get(0).getDescription());
            assertEquals("Java", skillList.get(1).getDescription());
            assertEquals("JUnit", skillList.get(2).getDescription());
            assertEquals("Git", skillList.get(3).getDescription());
        }
    }
}
