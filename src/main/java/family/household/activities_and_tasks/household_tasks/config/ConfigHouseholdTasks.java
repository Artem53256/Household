package family.household.activities_and_tasks.household_tasks.config;

import family.household.activities_and_tasks.household_tasks.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigHouseholdTasks {

    @Bean
    public CleaningOfPremises getCleaningOfPremises() {
        return new CleaningOfPremises();
    }
    @Bean
    public Dishwashing getDishwashing() {
        return new Dishwashing();
    }
    @Bean
    public LaundryAndIroning getLaundryAndIroning() {
        return new LaundryAndIroning();
    }
    @Bean
    public MaintainingOrder getMaintainingOrder() {
        return new MaintainingOrder();
    }
    @Bean
    public OrganizingStorageOfThings getOrganizingStorageOfThings() {
        return new OrganizingStorageOfThings();
    }
}
