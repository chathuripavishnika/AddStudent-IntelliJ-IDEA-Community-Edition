package model;

public class customer {
    private String Name;
    private String City;
    private String Id;
    private String Address;

    public String getName() {
        return Name;
    }

    public String getCity() {
        return City;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setCity(String city) {
        City = city;
    }

    public void setId(String id) {
        Id = id;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public String getId() {
        return Id;
    }

    public String getAddress() {
        return Address;
    }

    public customer(String name, String city, String id, String address) {
        Name = name;
        City = city;
        Id = id;
        Address = address;
    }
}
