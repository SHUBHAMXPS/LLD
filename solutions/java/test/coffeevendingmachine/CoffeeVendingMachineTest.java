package coffeevendingmachine;

import coffeevendingmachine.decorator.CaramelSyrupDecorator;
import coffeevendingmachine.decorator.Coffee;
import coffeevendingmachine.decorator.ExtraSugarDecorator;
import coffeevendingmachine.enums.CoffeeType;
import coffeevendingmachine.enums.Ingredient;
import coffeevendingmachine.factory.CoffeeFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CoffeeVendingMachineTest {

    @Test
    @DisplayName("Factory creates Espresso with correct price and recipe")
    void testFactoryCreatesEspresso() {
        Coffee espresso = CoffeeFactory.createCoffee(CoffeeType.ESPRESSO);
        assertEquals("Espresso", espresso.getCoffeeType());
        assertEquals(150, espresso.getPrice());
        Map<Ingredient, Integer> recipe = espresso.getRecipe();
        assertEquals(7, recipe.get(Ingredient.COFFEE_BEANS).intValue());
        assertEquals(30, recipe.get(Ingredient.WATER).intValue());
        assertFalse(recipe.containsKey(Ingredient.MILK));
    }

    @Test
    @DisplayName("Factory creates Latte with steamed milk")
    void testFactoryCreatesLatte() {
        Coffee latte = CoffeeFactory.createCoffee(CoffeeType.LATTE);
        assertEquals("Latte", latte.getCoffeeType());
        assertEquals(220, latte.getPrice());
        assertEquals(150, latte.getRecipe().get(Ingredient.MILK).intValue());
    }

    @Test
    @DisplayName("Factory creates Cappuccino")
    void testFactoryCreatesCappuccino() {
        Coffee cappuccino = CoffeeFactory.createCoffee(CoffeeType.CAPPUCCINO);
        assertEquals("Cappuccino", cappuccino.getCoffeeType());
        assertEquals(250, cappuccino.getPrice());
    }

    @Test
    @DisplayName("Extra sugar decorator adds cost and sugar to the recipe")
    void testExtraSugarDecorator() {
        Coffee coffee = new ExtraSugarDecorator(CoffeeFactory.createCoffee(CoffeeType.ESPRESSO));
        assertEquals("Espresso, Extra Sugar", coffee.getCoffeeType());
        assertEquals(160, coffee.getPrice());
        assertEquals(1, coffee.getRecipe().get(Ingredient.SUGAR).intValue());
    }

    @Test
    @DisplayName("Caramel syrup decorator adds cost and syrup to the recipe")
    void testCaramelSyrupDecorator() {
        Coffee coffee = new CaramelSyrupDecorator(CoffeeFactory.createCoffee(CoffeeType.ESPRESSO));
        assertEquals("Espresso, Caramel Syrup", coffee.getCoffeeType());
        assertEquals(180, coffee.getPrice());
        assertEquals(10, coffee.getRecipe().get(Ingredient.CARAMEL_SYRUP).intValue());
    }

    @Test
    @DisplayName("Decorators can be stacked and merge their recipes")
    void testStackedDecorators() {
        Coffee coffee = new CaramelSyrupDecorator(
                new ExtraSugarDecorator(CoffeeFactory.createCoffee(CoffeeType.ESPRESSO)));
        assertEquals("Espresso, Extra Sugar, Caramel Syrup", coffee.getCoffeeType());
        assertEquals(190, coffee.getPrice());
        Map<Ingredient, Integer> recipe = coffee.getRecipe();
        assertEquals(1, recipe.get(Ingredient.SUGAR).intValue());
        assertEquals(10, recipe.get(Ingredient.CARAMEL_SYRUP).intValue());
        assertEquals(7, recipe.get(Ingredient.COFFEE_BEANS).intValue());
    }

    @Test
    @DisplayName("Inventory reports availability based on stocked quantity")
    void testInventoryAvailability() {
        Inventory inventory = Inventory.getInstance();
        inventory.addStock(Ingredient.WATER, 1000);
        assertTrue(inventory.hasIngredients(Map.of(Ingredient.WATER, 500)));
        assertFalse(inventory.hasIngredients(Map.of(Ingredient.WATER, 5_000_000)));
    }

    @Test
    @DisplayName("Deducting ingredients reduces stock without going negative")
    void testInventoryDeduct() {
        Inventory inventory = Inventory.getInstance();
        inventory.addStock(Ingredient.MILK, 400);
        inventory.deductIngredients(Map.of(Ingredient.MILK, 300));
        assertTrue(inventory.hasIngredients(Map.of(Ingredient.MILK, 100)));
        assertFalse(inventory.hasIngredients(Map.of(Ingredient.MILK, 5_000_000)));
    }
}
