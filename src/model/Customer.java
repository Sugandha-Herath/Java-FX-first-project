package model;

public class Customer {
    private String name;
    private String tpNumber;
    private String product;
    private String address;

    public Customer(String name, String tpNumber, String product, String address) {
        this.name = name;
        this.tpNumber = tpNumber;
        this.product = product;
        this.address = address;
    }

    public Customer() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTpNumber() {
        return tpNumber;
    }

    public void setTpNumber(String tpNumber) {
        this.tpNumber = tpNumber;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", tpNumber='" + tpNumber + '\'' +
                ", product='" + product + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
