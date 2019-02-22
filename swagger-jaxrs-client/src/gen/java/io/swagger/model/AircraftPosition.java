package io.swagger.model;


import io.swagger.annotations.ApiModelProperty;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import com.fasterxml.jackson.annotation.JsonProperty;

public class AircraftPosition  {
  
  @ApiModelProperty(required = true, value = "Timestamp of the localisation (microsec since 1970-01-01, as in STANAG 4609) ")
 /**
   * Timestamp of the localisation (microsec since 1970-01-01, as in STANAG 4609) 
  **/
  private Long timestamp = null;

  @ApiModelProperty(required = true, value = "Latitude of the platform (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) ")
 /**
   * Latitude of the platform (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
  **/
  private Float latitude = null;

  @ApiModelProperty(required = true, value = "Longitude of the platform (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) ")
 /**
   * Longitude of the platform (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
  **/
  private Float longitude = null;

  @ApiModelProperty(required = true, value = "Meters over ground of the platform (with max 1 digits for precision, ground based on WGS84 ellipsoid) ")
 /**
   * Meters over ground of the platform (with max 1 digits for precision, ground based on WGS84 ellipsoid) 
  **/
  private Float altitude = null;

  @ApiModelProperty(required = true, value = "Ground speed of the aircraft in m/s (with 1 or 2 digits for precision) ")
 /**
   * Ground speed of the aircraft in m/s (with 1 or 2 digits for precision) 
  **/
  private Float groundSpeed = null;

  @ApiModelProperty(required = true, value = "Aircraft heading angle in degree (with 0 or 1 digits for precision) ")
 /**
   * Aircraft heading angle in degree (with 0 or 1 digits for precision) 
  **/
  private Float heading = null;
 /**
   * Timestamp of the localisation (microsec since 1970-01-01, as in STANAG 4609) 
   * @return timestamp
  **/
  @JsonProperty("timestamp")
  public Long getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Long timestamp) {
    this.timestamp = timestamp;
  }

  public AircraftPosition timestamp(Long timestamp) {
    this.timestamp = timestamp;
    return this;
  }

 /**
   * Latitude of the platform (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
   * @return latitude
  **/
  @JsonProperty("latitude")
  public Float getLatitude() {
    return latitude;
  }

  public void setLatitude(Float latitude) {
    this.latitude = latitude;
  }

  public AircraftPosition latitude(Float latitude) {
    this.latitude = latitude;
    return this;
  }

 /**
   * Longitude of the platform (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
   * @return longitude
  **/
  @JsonProperty("longitude")
  public Float getLongitude() {
    return longitude;
  }

  public void setLongitude(Float longitude) {
    this.longitude = longitude;
  }

  public AircraftPosition longitude(Float longitude) {
    this.longitude = longitude;
    return this;
  }

 /**
   * Meters over ground of the platform (with max 1 digits for precision, ground based on WGS84 ellipsoid) 
   * @return altitude
  **/
  @JsonProperty("altitude")
  public Float getAltitude() {
    return altitude;
  }

  public void setAltitude(Float altitude) {
    this.altitude = altitude;
  }

  public AircraftPosition altitude(Float altitude) {
    this.altitude = altitude;
    return this;
  }

 /**
   * Ground speed of the aircraft in m/s (with 1 or 2 digits for precision) 
   * @return groundSpeed
  **/
  @JsonProperty("ground_speed")
  public Float getGroundSpeed() {
    return groundSpeed;
  }

  public void setGroundSpeed(Float groundSpeed) {
    this.groundSpeed = groundSpeed;
  }

  public AircraftPosition groundSpeed(Float groundSpeed) {
    this.groundSpeed = groundSpeed;
    return this;
  }

 /**
   * Aircraft heading angle in degree (with 0 or 1 digits for precision) 
   * @return heading
  **/
  @JsonProperty("heading")
  public Float getHeading() {
    return heading;
  }

  public void setHeading(Float heading) {
    this.heading = heading;
  }

  public AircraftPosition heading(Float heading) {
    this.heading = heading;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AircraftPosition {\n");
    
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
    sb.append("    latitude: ").append(toIndentedString(latitude)).append("\n");
    sb.append("    longitude: ").append(toIndentedString(longitude)).append("\n");
    sb.append("    altitude: ").append(toIndentedString(altitude)).append("\n");
    sb.append("    groundSpeed: ").append(toIndentedString(groundSpeed)).append("\n");
    sb.append("    heading: ").append(toIndentedString(heading)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private static String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

