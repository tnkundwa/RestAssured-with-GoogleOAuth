package pojo2;

public class AddressPojo {
    private String street;
    private String city;
    private String suite;
    private String zipcode;
    private GeoPojo  geopojo;

    public AddressPojo(){
    }

    public AddressPojo(String street, String city, String suite, String zipcode, GeoPojo geopojo) {
        this.street = street;
        this.city = city;
        this.suite = suite;
        this.zipcode = zipcode;
        this.geopojo = geopojo;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getSuite() {
        return suite;
    }

    public void setSuite(String suite) {
        this.suite = suite;
    }

    public String getZipcode() {
        return zipcode;
    }

    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    public GeoPojo getGeopojo() {
        return geopojo;
    }

    public void setGeopojo(GeoPojo geopojo) {
        this.geopojo = geopojo;
    }
}
