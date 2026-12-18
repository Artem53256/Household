package family.household.activities_and_tasks.purchasing_goods.config;

import family.household.activities_and_tasks.purchasing_goods.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigPurchasingGoods {
    @Bean
    public ClothingAndFootwear getClothingAndFootwear() {
        return new ClothingAndFootwear();
    }
    @Bean
    public FoodProducts getFoodProducts() {
        return new FoodProducts();
    }
    @Bean
    public HomeGoods getHomeGoods() {
        return new HomeGoods();
    }
    @Bean
    public HouseholdChemicals getHouseholdChemicals() {
        return new HouseholdChemicals();
    }
    @Bean
    public HouseholdSupplies getHouseholdSupplies() {
        return new HouseholdSupplies();
    }
}
