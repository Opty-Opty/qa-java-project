package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class BurgerPriceParameterizedTest {

    private final float bunPrice;
    private final List<Float> ingredientPrices;
    private final float expectedPrice;

    private Burger burger;

    public BurgerPriceParameterizedTest(float bunPrice, List<Float> ingredientPrices, float expectedPrice) {
        this.bunPrice = bunPrice;
        this.ingredientPrices = ingredientPrices;
        this.expectedPrice = expectedPrice;
    }

    @Parameterized.Parameters(name = "Тест {index}: цена булки = {0}, цены ингредиентов = {1} -> итого = {2}")
    public static Object[][] getPriceData() {
        return new Object[][]{
                {100f, Collections.emptyList(), 200f},
                {100f, List.of(50f), 250f},
                {250.5f, Arrays.asList(100f, 200.5f, 50f), 851.5f},
                {0f, Arrays.asList(0f, 0f), 0f}
        };
    }

    @Before
    public void setUp() {
        burger = new Burger();
    }

    @Test
    public void getPriceReturnsCorrectTotalPrice() {
        Bun bunMock = Mockito.mock(Bun.class);
        Mockito.when(bunMock.getPrice()).thenReturn(bunPrice);
        burger.setBuns(bunMock);

        for (Float price : ingredientPrices) {
            Ingredient ingredientMock = Mockito.mock(Ingredient.class);
            Mockito.when(ingredientMock.getPrice()).thenReturn(price);
            burger.addIngredient(ingredientMock);
        }

        assertEquals(expectedPrice, burger.getPrice(), 0.001f);
    }
}
