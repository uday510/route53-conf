package com.app;

public class DnsPlan {

    public final int version;
    public final String ipAddress;

    public DnsPlan(int version, String ipAddress) {
        this.version = version;
        this.ipAddress = ipAddress;
    }


    @Override
    public String toString() {
        return "Plan v" + version + " -> " + ipAddress;
    }

    public int getVersion() {
        return version;
    }

    public String getIpAddress() {
        return ipAddress;
    }
}
