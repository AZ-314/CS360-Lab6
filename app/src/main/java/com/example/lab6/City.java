package com.example.lab6;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City>{
    private String city;
    private String province;

    /**
     * Constructor for the city class
     * @param city The name of the city
     * @param province The name of the province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     *
     * @return gets city attribute of the class
     */
    String getCityName(){
        return this.city;
    }

    /**
     *
     * @return gets province attribute of the class
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     *
     * @param other the other city that this.city is compared with
     * @return negative if this.city comes before other
     */
    @Override
    public int compareTo(City other){
        return this.city.compareTo(other.getCityName()) ;
    }

    /**
     * Overriding equals() so that hasCity() can be tested correctly
     * @param o  the reference object with which to compare.
     * @return a boolean value, true for equality
     */
    @Override
    public boolean equals(Object o)
    {
        if( o == null || this.getClass() != o.getClass() ) return false ;
        City other = (City) o ;
        return city.equals(other.getCityName()) && province.equals(other.getProvinceName()) ;
    }

}
