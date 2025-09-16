package org.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class TestLion {

    @Mock
    private Feline feline;

    @Test
    public void testDoesHaveManMale() throws Exception {
        Lion lion = new Lion("Самец", feline);
        assertTrue("Самец должен иметь гриву", lion.doesHaveMane());
    }

    @Test
    public void testDoesHaveManFemale() throws Exception {
        Lion lion = new Lion("Самка", feline);
        assertFalse("Самка не должна иметь гриву", lion.doesHaveMane());
    }

    @Test
    public void testDoesHaveManUnknown() {
        Exception exception = assertThrows(Exception.class,
                () -> new Lion("Неизвестно", feline));
        assertEquals("Используйте допустимые значения пола животного - самец или самка",
                exception.getMessage());
    }

    @Test
    public void testGetKittens() throws Exception {
        int expectedKittens = 3;
        when(feline.getKittens()).thenReturn(expectedKittens);
        Lion lion = new Lion("Самец", feline);
        int actualKittens = lion.getKittens();
        assertEquals(expectedKittens, actualKittens);
    }

    @Test
    public void testGetFood() throws Exception {
        List<String> expectedFood = Arrays.asList("Животные", "Птицы", "Рыба");
        when(feline.getFood("Хищник")).thenReturn(expectedFood);
        Lion lion = new Lion("Самка", feline);
        List<String> result = lion.getFood();
        assertEquals(expectedFood, result);
    }
}