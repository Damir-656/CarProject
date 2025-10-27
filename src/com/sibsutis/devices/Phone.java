package com.sibsutis.devices;

public class Phone extends Device {

    public Phone(int id, int price) {
        super(id, price, null);
    }

    public Phone(int id, int price, String ip) {
        super(id, price, ip);
    }

    @Override
    public String getDeviceType() {
        return "Phone";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Phone)) return false;
        Phone p = (Phone) obj;
        return getId() == p.getId() && getPrice() == p.getPrice();
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(getId()) + Integer.hashCode(getPrice());
    }
}
