package io.swagger.model;

import io.swagger.model.DCStreamStatusSensors;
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

public class DCStreamStatus  {
  
  @ApiModelProperty(required = true, value = "Timestamp of stream status information (microsec since 1970-01-01, as in STANAG 4609) ")
 /**
   * Timestamp of stream status information (microsec since 1970-01-01, as in STANAG 4609) 
  **/
  private Long timestamp = null;

  @ApiModelProperty(required = true, value = "")
  private List<DCStreamStatusSensors> sensors = new ArrayList<DCStreamStatusSensors>();
 /**
   * Timestamp of stream status information (microsec since 1970-01-01, as in STANAG 4609) 
   * @return timestamp
  **/
  @JsonProperty("timestamp")
  public Long getTimestamp() {
    return timestamp;
  }

  private boolean success;

    @JsonProperty("success")
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setTimestamp(Long timestamp) {
    this.timestamp = timestamp;
  }

  public DCStreamStatus timestamp(Long timestamp) {
    this.timestamp = timestamp;
    return this;
  }

 /**
   * Get sensors
   * @return sensors
  **/
  @JsonProperty("sensors")
  public List<DCStreamStatusSensors> getSensors() {
    return sensors;
  }

  public void setSensors(List<DCStreamStatusSensors> sensors) {
    this.sensors = sensors;
  }

  public DCStreamStatus sensors(List<DCStreamStatusSensors> sensors) {
    this.sensors = sensors;
    return this;
  }

  public DCStreamStatus addSensorsItem(DCStreamStatusSensors sensorsItem) {
    this.sensors.add(sensorsItem);
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DCStreamStatus {\n");
    
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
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

