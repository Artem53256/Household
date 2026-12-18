package family.household.activities_and_tasks.family_care.config;

import family.household.activities_and_tasks.family_care.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigFamilyCare {
    @Bean
    public AssistingWithStudies getAssistingWithStudies() {
        return new AssistingWithStudies();
    }
    @Bean
    public MedicalCare getMedicalCare() {
        return new MedicalCare();
    }
    @Bean
    public OrganizingMeals getOrganizingMeals() {
        return new OrganizingMeals();
    }
    @Bean
    public PlanningLeisureActivities getPlanningLeisureActivities() {
        return new PlanningLeisureActivities();
    }
    @Bean
    public PsychologicalSupport getPsychologicalSupport() {
        return new PsychologicalSupport();
    }
}
