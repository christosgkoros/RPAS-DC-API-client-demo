package io.swagger.model;

import io.swagger.model.SensorStatus;
import java.util.ArrayList;
import java.util.List;

import io.swagger.annotations.ApiModelProperty;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import com.fasterxml.jackson.annotation.JsonProperty;

public class SensorsStatus  {
  
  @ApiModelProperty(example = "1508399808000000", required = true, value = "Timestamp of sensor status (microsec since 1970-01-01, as in STANAG 4609) ")
 /**
   * Timestamp of sensor status (microsec since 1970-01-01, as in STANAG 4609) 
  **/
  private Long timestamp = null;

  @ApiModelProperty(example = "1", required = true, value = "Number of sensors installed in RPAS, must be equal to number of element in sensors array ")
 /**
   * Number of sensors installed in RPAS, must be equal to number of element in sensors array 
  **/
  private Integer numberOfSensors = null;

  @ApiModelProperty(required = true, value = "List of sensors with current status")
 /**
   * List of sensors with current status
  **/
  private List<SensorStatus> sensors = new ArrayList<SensorStatus>();
 /**
   * Timestamp of sensor status (microsec since 1970-01-01, as in STANAG 4609) 
   * @return timestamp
  **/
  @JsonProperty("timestamp")
  public Long getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Long timestamp) {
    this.timestamp = timestamp;
  }

  public SensorsStatus timestamp(Long timestamp) {
    this.timestamp = timestamp;
    return this;
  }

 /**
   * Number of sensors installed in RPAS, must be equal to number of element in sensors array 
   * minimum: 1
   * @return numberOfSensors
  **/
  @JsonProperty("number_of_sensors")
  public Integer getNumberOfSensors() {
    return numberOfSensors;
  }

  public void setNumberOfSensors(Integer numberOfSensors) {
    this.numberOfSensors = numberOfSensors;
  }

  public SensorsStatus numberOfSensors(Integer numberOfSensors) {
    this.numberOfSensors = numberOfSensors;
    return this;
  }

 /**
   * List of sensors with current status
   * @return sensors
  **/
  @JsonProperty("sensors")
  public List<SensorStatus> getSensors() {
    return sensors;
  }

  public void setSensors(List<SensorStatus> sensors) {
    this.sensors = sensors;
  }

  public SensorsStatus sensors(List<SensorStatus> sensors) {
    this.sensors = sensors;
    return this;
  }

  public SensorsStatus addSensorsItem(SensorStatus sensorsItem) {
    this.sensors.add(sensorsItem);
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SensorsStatus {\n");
    
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
    sb.append("    numberOfSensors: ").append(toIndentedString(numberOfSensors)).append("\n");
    sb.append("    sensors: ").append(toIndentedString(sensors)).append("\n");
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

