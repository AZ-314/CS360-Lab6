package com.example.lab6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>() ;

    /**
     * @param city the city you want to add to list cities
     * @throws IllegalArgumentException if the city is already in the list
     */
    public void add(City city)
    {
        if(cities.contains(city)){
            //an exception is a class, so what you're doing
            //is instantiating the object
            throw new IllegalArgumentException("City already exists") ;
        }
        cities.add(city) ;
    }

    /**
     * @return the sorted cities list; sorted by city
     */
    public List<City> getCities(){
        Collections.sort(cities) ;
        return cities ;
    }

    /**
     *
     * @param city you want to check if city is in cities
     * @return a boolean, true if city is in cities
     */
    public boolean hasCity(City city){
        return cities.contains(city);
    }

    /**
     *
     * @return the number of cities in cities
     */
    public int countCities(){
        return cities.size() ;
    }

    /**
     * deletes city from cities, if present
     * @param city the city to be deleted, if present
     * @throws IllegalArgumentException if city not present in cities
     */
    public void deleteCity( City city )
    {
        if(cities.contains(city)) cities.remove(city) ;
        else throw new IllegalArgumentException() ;
    }

}
