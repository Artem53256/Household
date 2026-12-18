package family.household.activities_and_tasks.space_organization.config;

import family.household.activities_and_tasks.space_organization.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigSpaceOrganization {
    @Bean
    public ArrangingStorageSystems getArrangingStorageSystems() {
        return new ArrangingStorageSystems();
    }
    @Bean
    public CreatingRelaxationAreas getCreatingRelaxationAreas() {
        return new CreatingRelaxationAreas();
    }
    @Bean
    public InteriorDecoration getInteriorDecoration() {
        return new InteriorDecoration();
    }
    @Bean
    public OrganizingWorkspaces getOrganizingWorkspaces() {
        return new OrganizingWorkspaces();
    }
    @Bean
    public PlanningLivingSpace getPlanningLivingSpace() {
        return new PlanningLivingSpace();
    }
}
