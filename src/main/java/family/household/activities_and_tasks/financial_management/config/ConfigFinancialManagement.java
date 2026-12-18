package family.household.activities_and_tasks.financial_management.config;

import family.household.activities_and_tasks.financial_management.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigFinancialManagement {
    @Bean
    public BudgetPlanning getBudgetPlanning() {
        return new BudgetPlanning();
    }

    @Bean
    public Investing getInvesting() {
        return new Investing();
    }

    @Bean
    public MonitoringExpenses getMonitoringExpenses() {
        return new MonitoringExpenses();
    }

    @Bean
    public PayingUtilityBills getPayingUtilityBills() {
        return new PayingUtilityBills();
    }

    @Bean
    public SavingMoney getSavingMoney() {
        return new SavingMoney();
    }

}
