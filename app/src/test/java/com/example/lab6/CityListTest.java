package com.example.lab6;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CityListTest {

    private City mockCity()
    {
        return new City("Lahore", "Punjab") ;
    }
    private CityList mockCitylist(){
        CityList citylist = new CityList() ;
        citylist.add(mockCity()) ;
        return citylist ;
    }

    @Test
    void testAdd()
    {
        CityList testCityList = new CityList() ;
        testCityList = mockCitylist() ;
        assertEquals(1, testCityList.getCities().size()) ;
        City city = new City("Karachi", "Sindh") ;
        testCityList.add(city) ;
        assertEquals(2, testCityList.getCities().size());
        assertTrue(testCityList.getCities().contains(city)) ;
    }
    @Test
    void testAddException()
    {
        CityList testCityList = new CityList() ;
        testCityList = mockCitylist() ;
        City city = new City("Karachi", "Sindh") ;
        testCityList.add(city) ;

        CityList finalTestCityList = testCityList;
        assertThrows( IllegalArgumentException.class, () -> {
            finalTestCityList.add(city) ;
        }) ;

    }
    @Test
    void testGetCities() {
        CityList cityList = mockCitylist();
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Karachi", "Sindh");
        cityList.add(city);
        // Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }
    @Test
    void testHasCity()
    {
        CityList citylist = mockCitylist() ;
        City other = new City("Lahore", "Punjab") ;
        assertTrue( citylist.getCities().contains(other)) ;
    }

    @Test
    void testCountCities()
    {
        CityList citylist = mockCitylist() ;
        assertEquals(1, citylist.countCities());
        City other = new City("Quetta", "Balochistan") ;
        citylist.add(other) ;
        assertEquals(2, citylist.countCities());
    }

    @Test
    void testDeleteCity()
    {
        CityList citylist = mockCitylist() ;
        City other = new City("Quetta", "Balochistan") ;
        citylist.add(other) ;
        assertEquals(2, citylist.getCities().size());
        citylist.deleteCity(other);
        assertEquals(1, citylist.getCities().size());
        assertThrows(IllegalArgumentException.class, () -> {
            citylist.deleteCity(other);
    }) ;

    }

}
