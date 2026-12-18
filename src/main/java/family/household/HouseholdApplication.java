package family.household;

import family.household.activities_and_tasks.external_communications.ExternalCommunications;
import family.household.activities_and_tasks.family_care.FamilyCare;
import family.household.activities_and_tasks.financial_management.FinancialManagement;
import family.household.activities_and_tasks.household_tasks.HouseholdTasks;
import family.household.activities_and_tasks.purchasing_goods.PurchasingGoods;
import family.household.activities_and_tasks.space_organization.SpaceOrganization;
import family.household.activities_and_tasks.technical_maintenance.TechnicalMaintenance;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.ArrayList;
import java.util.List;

/**
 * Entry point of the Household Management application.
 * <p>
 * Starts a Spring Boot context, then prints every household category
 * with its registered task beans as a formatted list.
 */
@SpringBootApplication
public class HouseholdApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(HouseholdApplication.class, args);

        // Empty line to separate Spring startup logs from our own output
        System.out.println();
        System.out.println("Household Management:\n");

        printActivitiesAndTasks(context, ExternalCommunications.class);
        printActivitiesAndTasks(context, FamilyCare.class);
        printActivitiesAndTasks(context, FinancialManagement.class);
        printActivitiesAndTasks(context, HouseholdTasks.class);
        printActivitiesAndTasks(context, PurchasingGoods.class);
        printActivitiesAndTasks(context, SpaceOrganization.class);
        printActivitiesAndTasks(context, TechnicalMaintenance.class);
    }

    /**
     * Prints all beans of the given category as a formatted list.
     * <p>
     * The category name is printed in Title Case as a heading,
     * each task is printed as a list item in Sentence Case.
     *
     * @param context  Spring application context to search beans in
     * @param category category class (e.g. ExternalCommunications.class)
     * @param <T>      common base type of all beans in this category
     */
    private static <T extends HouseholdActivityBase> void printActivitiesAndTasks(
            ApplicationContext context, Class<T> category) {

        // Category name — Title Case: each word capitalized, like a heading
        String formattedName = toFormattedName(category.getSimpleName(), true);
        System.out.println();
        System.out.println(formattedName + ":");

        // Collect all beans of the given type in a single pass over the context
        List<T> beans = new ArrayList<>();
        for (String beanName : context.getBeanDefinitionNames()) {
            Object bean = context.getBean(beanName);
            if (category.isInstance(bean)) {
                beans.add(category.cast(bean));
            }
        }

        // Print tasks — Sentence Case: only the first word capitalized
        for (int i = 0; i < beans.size(); i++) {
            // Items are separated by semicolons, the last one ends with a period
            String lastSymbol = ";";
            if (i == beans.size() - 1) {
                lastSymbol = ".";
            }
            System.out.println(" - " + toFormattedName(beans.get(i).getName(), false) + lastSymbol);
        }
    }

    /**
     * Converts a CamelCase name into readable text.
     * <p>
     * Example: "ExternalCommunications" ->
     * isTitleCase = true  -> "External Communications"
     * isTitleCase = false -> "External communications"
     *
     * @param simpleName  class or task name in CamelCase
     * @param isTitleCase true — every word capitalized (for headings);
     *                    false — only the first word capitalized (for list items)
     * @return formatted name, or the input as is if it is null or empty
     */
    private static String toFormattedName(String simpleName, boolean isTitleCase) {
        if (simpleName == null || simpleName.isEmpty()) {
            return simpleName;
        }

        // Regex: insert a space before each uppercase letter, except the first one
        // (?<!^) — negative lookbehind: do not match if the letter is at the start of the string
        // ([A-Z]) — capture any uppercase letter
        // " $1" — replace with a space followed by the captured letter
        String spaced = simpleName.replaceAll("(?<!^)([A-Z])", " $1");

        String[] words = spaced.split(" ");
        StringBuilder finalResult = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            // Lowercase first, then capitalize what is needed —
            // this guarantees a uniform result regardless of the input case
            String word = words[i].toLowerCase();

            // Capitalize the first letter if this is Title Case OR this is the first word
            if (isTitleCase || i == 0) {
                word = Character.toUpperCase(word.charAt(0)) + word.substring(1);
            }

            if (i > 0) {
                finalResult.append(' ');
            }
            finalResult.append(word);
        }

        return finalResult.toString();
    }
}