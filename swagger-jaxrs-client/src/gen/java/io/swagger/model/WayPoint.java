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

public class WayPoint  {
  
  @ApiModelProperty(example = "1", required = true, value = "Id of the WayPoint ")
 /**
   * Id of the WayPoint 
  **/
  private Integer id = null;

  @ApiModelProperty(example = "Loiter", required = true, value = "Description of the waypoint, example: Loiter, Return home, target XXX ")
 /**
   * Description of the waypoint, example: Loiter, Return home, target XXX 
  **/
  private String description = null;

  @ApiModelProperty(required = true, value = "Latitude of the waypoint (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) ")
 /**
   * Latitude of the waypoint (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
  **/
  private Float latitude = null;

  @ApiModelProperty(required = true, value = "Longitude of the waypoint (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) ")
 /**
   * Longitude of the waypoint (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
  **/
  private Float longitude = null;

  @ApiModelProperty(required = true, value = "Meters over ground of the waypoint (with max 1 digits for precision, ground based on WGS84 ellipsoid) ")
 /**
   * Meters over ground of the waypoint (with max 1 digits for precision, ground based on WGS84 ellipsoid) 
  **/
  private Float altitude = null;
 /**
   * Id of the WayPoint 
   * minimum: 0
   * @return id
  **/
  @JsonProperty("id")
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public WayPoint id(Integer id) {
    this.id = id;
    return this;
  }

 /**
   * Description of the waypoint, example: Loiter, Return home, target XXX 
   * @return description
  **/
  @JsonProperty("description")
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public WayPoint description(String description) {
    this.description = description;
    return this;
  }

 /**
   * Latitude of the waypoint (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
   * @return latitude
  **/
  @JsonProperty("latitude")
  public Float getLatitude() {
    return latitude;
  }

  public void setLatitude(Float latitude) {
    this.latitude = latitude;
  }

  public WayPoint latitude(Float latitude) {
    this.latitude = latitude;
    return this;
  }

 /**
   * Longitude of the waypoint (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
   * @return longitude
  **/
  @JsonProperty("longitude")
  public Float getLongitude() {
    return longitude;
  }

  public void setLongitude(Float longitude) {
    this.longitude = longitude;
  }

  public WayPoint longitude(Float longitude) {
    this.longitude = longitude;
    return this;
  }

 /**
   * Meters over ground of the waypoint (with max 1 digits for precision, ground based on WGS84 ellipsoid) 
   * @return altitude
  **/
  @JsonProperty("altitude")
  public Float getAltitude() {
    return altitude;
  }

  public void setAltitude(Float altitude) {
    this.altitude = altitude;
  }

  public WayPoint altitude(Float altitude) {
    this.altitude = altitude;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WayPoint {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    latitude: ").append(toIndentedString(latitude)).append("\n");
    sb.append("    longitude: ").append(toIndentedString(longitude)).append("\n");
    sb.append("    altitude: ").append(toIndentedString(altitude)).append("\n");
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

