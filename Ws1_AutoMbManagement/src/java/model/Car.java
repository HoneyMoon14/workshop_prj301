package model;

public class Car {

    String  carName, manufacturer;
    Double price;
    int releasedYear,carId;

    public Car(int carId, String carName, String manufacturer ,Double price, int releasedYear) {
        this.carId = carId;
        this.carName = carName;
        this.manufacturer = manufacturer;
        this.price = price;
        this.releasedYear = releasedYear;
    }
    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public int getReleasedYear() {
        return releasedYear;
    }

    public void setReleasedYear(int releasedYear) {
        this.releasedYear = releasedYear;
    }

    @Override
    public String toString() {
        return "Car{" + "carName=" + carName + ", manufacturer=" + manufacturer + ", price=" + price + ", releasedYear=" + releasedYear + ", carId=" + carId + '}';
    }

    
}
