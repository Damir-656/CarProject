package com.sibsutis.devices;

public class PersonalComputer extends Device {

    public PersonalComputer(int id, int price) {
        super(id, price, null);
    }

    public PersonalComputer(int id, int price, String ip) {
        super(id, price, ip);
    }

    @Override
    public String getDeviceType() {
        return "PersonalComputer";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof PersonalComputer)) return false;
        PersonalComputer pc = (PersonalComputer) obj;
        return getId() == pc.getId() && getPrice() == pc.getPrice();
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(getId()) + Integer.hashCode(getPrice());
    }
}
