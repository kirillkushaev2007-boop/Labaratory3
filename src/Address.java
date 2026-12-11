import java.util.Objects;

public class Address {
    private String city;
    private String street;
    private int house;
    private int floor;

    public Address(String city, String street, int house, int floor) {
        this.city = city;
        this.street = street;
        this.house = house;
        this.floor = floor;
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, street, house, floor);
    }

    @Override
    public boolean equals(Object otherObject) {

        // проверяем объекты на идентичноть - равенство их ссылок
        if (this == otherObject) return true;

        // проверяем, что второй объект не равен null
        if (otherObject == null) return false;

        // если классы объектов не совпадают, то они не равны
        if (getClass() != otherObject.getClass()) return false;

        if (((Address) otherObject).getCity().equals(this.city)
                && ((Address) otherObject).getHouse() == this.house
                && ((Address) otherObject).getStreet().equals(this.street)
                && ((Address) otherObject).getFloor() == this.floor)
            return true;
        else return false;
    }


    public String getCity() {
        return city;
    }

    public String getStreet() {
        return street;
    }

    public int getHouse() {
        return house;
    }

    public int getFloor() {
        return floor;
    }
}
