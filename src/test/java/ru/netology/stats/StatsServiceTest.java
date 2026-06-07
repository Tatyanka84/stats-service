package ru.netology.stats;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StatsServiceTest {
    StatsService service = new StatsService();
    long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};


    @Test
    public void shouldCalculateSum() {
        assertEquals(180, service.calculateSum(sales));

    }


    @Test
    public void shouldCalculateAverage() {
        assertEquals(15, service.calculateAverage(sales));

    }
    @Test
    public void shouldFindLastMaxMonth() {
        assertEquals(8, service.calculateMaxMonth(sales));

    }
    @Test
    public void shouldFindLastMinMonth(){
        assertEquals(9, service.calculateMinMonth(sales));

    }
    @Test
    public void shouldCountMonthsBelowAverage() {
        assertEquals(5, service.countMonthsBelowAverage(sales));

    }
    @Test
    public void shouldCountMonthsAboveAverage() {
        assertEquals(5, service.countMonthsAboveAverage(sales));
    }
}
