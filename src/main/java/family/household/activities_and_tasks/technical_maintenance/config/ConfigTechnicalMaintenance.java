package family.household.activities_and_tasks.technical_maintenance.config;

import family.household.activities_and_tasks.technical_maintenance.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigTechnicalMaintenance {
    @Bean
    public CaringForFurniture getCaringForFurniture() {
        return new CaringForFurniture();
    }
    @Bean
    public CheckingElectricalWiring getCheckingElectricalWiring() {
        return new CheckingElectricalWiring();
    }
    @Bean
    public MaintainingPlumbing getMaintainingPlumbing() {
        return new MaintainingPlumbing();
    }
    @Bean
    public RepairingHomeAppliances getRepairingHomeAppliances() {
        return new RepairingHomeAppliances();
    }
    @Bean
    public RepairingPremises getRepairingPremises() {
        return new RepairingPremises();
    }

}
