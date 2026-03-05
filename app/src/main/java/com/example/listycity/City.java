package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {

    /** Name of the city. */
    private String city;

    /** Name of the province. */
    private String province;

    /**
     * Creates a City object.
     * @param city city name
     * @param province province name
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city name.
     * @return city name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Gets the province name.
     * @return province name
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares cities lexicographically by city name.
     * @param other another city
     * @return comparison result
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Checks if two City objects are equal by city and province.
     * @param o other object
     * @return true if equal, otherwise false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return Objects.equals(city, other.city) &&
                Objects.equals(province, other.province);
    }

    /**
     * Hash code consistent with equals().
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}