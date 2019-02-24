package org.cgoro.rpas.dc.demo.simulation.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FlightPositionBean {

    private Float longitude;
    private Float latitude;
    private Float altitude;
    private Float heading;
    private Float groundSpeed;

    @Value(value = "${mission.distance.autonomy}")
    private int distanceAutonomy;
    @Value(value = "${mission.time.autonomy}")
    private int timeAutonomy;

    public Float getGroundSpeed() {
        synchronized (this) {
            return groundSpeed;
        }
    }

    public void setGroundSpeed(Float groundSpeed) {
        synchronized (this) {
            this.groundSpeed = groundSpeed;
        }
    }

    public Float getHeading() {
        synchronized (this) {
            return heading;
        }
    }

    public void setHeading(Float heading) {
        synchronized (this) {
            this.heading = heading;
        }
    }

    public Float getLongitude() {
        synchronized (this) {
            return longitude;
        }
    }

    public void setLongitude(Float longitude) {
        synchronized (this) {
            this.longitude = longitude;
        }
    }

    public Float getLatitude() {
        synchronized (this) {
            return latitude;
        }
    }

    public void setLatitude(Float latitude) {
        synchronized (this) {
            this.latitude = latitude;
        }
    }

    public Float getAltitude() {
        synchronized (this) {
            return altitude;
        }
    }

    public void setAltitude(Float altitude) {
        synchronized (this) {
            this.altitude = altitude;
        }
    }

    public int getDistanceAutonomy() {
        return distanceAutonomy;
    }

    public FlightPositionBean setDistanceAutonomy(int distanceAutonomy) {
        this.distanceAutonomy = distanceAutonomy;
        return this;
    }

    public int getTimeAutonomy() {
        return timeAutonomy;
    }

    public FlightPositionBean setTimeAutonomy(int timeAutonomy) {
        this.timeAutonomy = timeAutonomy;
        return this;
    }

    @Override
    public String toString() {
        return "FlightPositionBean{" +
                "longitude=" + longitude +
                ", latitude=" + latitude +
                ", altitude=" + altitude +
                ", heading=" + heading +
                ", groundSpeed=" + groundSpeed +
                ", distanceAutonomy=" + distanceAutonomy +
                ", timeAutonomy=" + timeAutonomy +
                '}';
    }
}
