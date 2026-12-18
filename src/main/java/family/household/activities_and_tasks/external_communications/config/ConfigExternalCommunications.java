package family.household.activities_and_tasks.external_communications.config;

import family.household.activities_and_tasks.external_communications.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigExternalCommunications {
    @Bean
    public CommunicatingWithNeighbors getCommunicatingWithNeighbors() {
        return new CommunicatingWithNeighbors();
    }
    @Bean
    public InteractingWithUtilityServices getInteractingWithUtilityServices() {
        return new InteractingWithUtilityServices();
    }
    @Bean
    public OrganizingMoves getOrganizingMoves() {
        return new OrganizingMoves();
    }
    @Bean
    public ResolvingLegalIssues getResolvingLegalIssues() {
        return new ResolvingLegalIssues();
    }
    @Bean
    public WorkingWithServiceCenters getWorkingWithServiceCenters() {
        return new WorkingWithServiceCenters();
    }
}
