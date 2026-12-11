package model;

public class customer {
    private String Name;
    private String City;
    private String Id;
    private String Address;

    public customer(String name, String city, String id, String address) {
        Name = name;
        City = city;
        Id = id;
        Address = address;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    @Override
    public String toString() {
        return "customer{" +
                "Name='" + Name + '\'' +
                ", City='" + City + '\'' +
                ", Id='" + Id + '\'' +
                ", Address='" + Address + '\'' +
                '}';
    }
}
