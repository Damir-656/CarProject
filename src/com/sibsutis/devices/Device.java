package com.sibsutis.devices;

import com.sibsutis.Printable;

public abstract class Device implements Printable {
    private int id;
    private int price;
    private String ip;

    public Device(int id, int price, String ip) {
        this.id = id;
        this.price = price;
        this.ip = ip;
    }

    public int getId() {
        return id;
    }

    public int getPrice() {
        return price;
    }

    public String getIp() {
        return ip;
    }

    @Override
    public String print() {
        return String.format("ID: %d, Type: %s, Price: %d, IP: %s",
                id, getDeviceType(), price, ip != null ? ip : "нет IP");
    }

    public abstract String getDeviceType();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Device)) return false;
        Device device = (Device) o;
        return id == device.id && price == device.price &&
                ((ip == null && device.ip == null) || (ip != null && ip.equals(device.ip)));
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, price, ip);
    }
}
