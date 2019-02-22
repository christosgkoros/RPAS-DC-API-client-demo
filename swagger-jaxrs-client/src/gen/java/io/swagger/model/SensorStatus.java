package io.swagger.model;

import io.swagger.annotations.ApiModel;

import io.swagger.annotations.ApiModelProperty;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
  * Current status of a sensor
 **/
@ApiModel(description="Current status of a sensor")
public class SensorStatus  {
  
  @ApiModelProperty(required = true, value = "Name of sensor. Name can be retrieved using /config/missioninfo and/or through the web interface. ")
 /**
   * Name of sensor. Name can be retrieved using /config/missioninfo and/or through the web interface. 
  **/
  private String sensor = null;

  @ApiModelProperty(required = true, value = "Is the sensor activated on board")
 /**
   * Is the sensor activated on board
  **/
  private Boolean activated = null;

  @ApiModelProperty(required = true, value = "Transmission status of data from the sensor:   0: if offline   1: if data is send to LGCS   2: if data is send to RPAS_DC ")
 /**
   * Transmission status of data from the sensor:   0: if offline   1: if data is send to LGCS   2: if data is send to RPAS_DC 
  **/
  private Integer transmission = null;
 /**
   * Name of sensor. Name can be retrieved using /config/missioninfo and/or through the web interface. 
   * @return sensor
  **/
  @JsonProperty("sensor")
  public String getSensor() {
    return sensor;
  }

  public void setSensor(String sensor) {
    this.sensor = sensor;
  }

  public SensorStatus sensor(String sensor) {
    this.sensor = sensor;
    return this;
  }

 /**
   * Is the sensor activated on board
   * @return activated
  **/
  @JsonProperty("activated")
  public Boolean isActivated() {
    return activated;
  }

  public void setActivated(Boolean activated) {
    this.activated = activated;
  }

  public SensorStatus activated(Boolean activated) {
    this.activated = activated;
    return this;
  }

 /**
   * Transmission status of data from the sensor:   0: if offline   1: if data is send to LGCS   2: if data is send to RPAS_DC 
   * @return transmission
  **/
  @JsonProperty("transmission")
  public Integer getTransmission() {
    return transmission;
  }

  public void setTransmission(Integer transmission) {
    this.transmission = transmission;
  }

  public SensorStatus transmission(Integer transmission) {
    this.transmission = transmission;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SensorStatus {\n");
    
    sb.append("    sensor: ").append(toIndentedString(sensor)).append("\n");
    sb.append("    activated: ").append(toIndentedString(activated)).append("\n");
    sb.append("    transmission: ").append(toIndentedString(transmission)).append("\n");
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

