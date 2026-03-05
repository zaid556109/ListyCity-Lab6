package com.example.listycity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CityListTest {

    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    public void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    public void testAddException() {
        CityList cityList = mockCityList();

        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    public void testGetCities() {
        CityList cityList = mockCityList();

        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);

        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }


    @Test
    public void testGetCitiesSortsMultiple() {
        CityList cityList = new CityList();
        City a = new City("Edmonton", "Alberta");
        City b = new City("Calgary", "Alberta");
        City c = new City("Banff", "Alberta");

        cityList.add(a);
        cityList.add(b);
        cityList.add(c);

        assertEquals("Banff", cityList.getCities().get(0).getCityName());
        assertEquals("Calgary", cityList.getCities().get(1).getCityName());
        assertEquals("Edmonton", cityList.getCities().get(2).getCityName());
    }

    @Test
    public void testHasCityTrue() {
        CityList cityList = new CityList();
        City city = new City("Edmonton", "Alberta");
        cityList.add(city);

        assertTrue(cityList.hasCity(new City("Edmonton", "Alberta")));
    }

    @Test
    public void testHasCityFalse() {
        CityList cityList = new CityList();
        cityList.add(new City("Edmonton", "Alberta"));

        assertFalse(cityList.hasCity(new City("Calgary", "Alberta")));
    }

    @Test
    public void testDeleteRemovesCity() {
        CityList cityList = new CityList();
        City city = new City("Edmonton", "Alberta");
        cityList.add(city);

        cityList.delete(new City("Edmonton", "Alberta"));

        assertFalse(cityList.hasCity(new City("Edmonton", "Alberta")));
        assertEquals(0, cityList.countCities());
    }

    @Test
    public void testDeleteThrowsIfMissing() {
        CityList cityList = new CityList();
        cityList.add(new City("Edmonton", "Alberta"));

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(new City("Calgary", "Alberta"));
        });
    }

    @Test
    public void testCountCities() {
        CityList cityList = new CityList();
        assertEquals(0, cityList.countCities());

        cityList.add(new City("Edmonton", "Alberta"));
        cityList.add(new City("Calgary", "Alberta"));

        assertEquals(2, cityList.countCities());
    }
}