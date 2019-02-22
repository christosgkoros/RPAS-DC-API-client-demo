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

public class AircraftAutonomy  {
  
  @ApiModelProperty(required = true, value = "Timestamp of autonomy computation (microsec since 1970-01-01, as in STANAG 4609) ")
 /**
   * Timestamp of autonomy computation (microsec since 1970-01-01, as in STANAG 4609) 
  **/
  private Long timestamp = null;

  @ApiModelProperty(required = true, value = "distance in kilometers")
 /**
   * distance in kilometers
  **/
  private Integer estimateDistanceAutonomy = null;

  @ApiModelProperty(required = true, value = "duration in minutes")
 /**
   * duration in minutes
  **/
  private Integer estimateTimeAutonomy = null;
 /**
   * Timestamp of autonomy computation (microsec since 1970-01-01, as in STANAG 4609) 
   * @return timestamp
  **/
  @JsonProperty("timestamp")
  public Long getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Long timestamp) {
    this.timestamp = timestamp;
  }

  public AircraftAutonomy timestamp(Long timestamp) {
    this.timestamp = timestamp;
    return this;
  }

 /**
   * distance in kilometers
   * @return estimateDistanceAutonomy
  **/
  @JsonProperty("estimate_distance_autonomy")
  public Integer getEstimateDistanceAutonomy() {
    return estimateDistanceAutonomy;
  }

  public void setEstimateDistanceAutonomy(Integer estimateDistanceAutonomy) {
    this.estimateDistanceAutonomy = estimateDistanceAutonomy;
  }

  public AircraftAutonomy estimateDistanceAutonomy(Integer estimateDistanceAutonomy) {
    this.estimateDistanceAutonomy = estimateDistanceAutonomy;
    return this;
  }

 /**
   * duration in minutes
   * @return estimateTimeAutonomy
  **/
  @JsonProperty("estimate_time_autonomy")
  public Integer getEstimateTimeAutonomy() {
    return estimateTimeAutonomy;
  }

  public void setEstimateTimeAutonomy(Integer estimateTimeAutonomy) {
    this.estimateTimeAutonomy = estimateTimeAutonomy;
  }

  public AircraftAutonomy estimateTimeAutonomy(Integer estimateTimeAutonomy) {
    this.estimateTimeAutonomy = estimateTimeAutonomy;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AircraftAutonomy {\n");
    
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
    sb.append("    estimateDistanceAutonomy: ").append(toIndentedString(estimateDistanceAutonomy)).append("\n");
    sb.append("    estimateTimeAutonomy: ").append(toIndentedString(estimateTimeAutonomy)).append("\n");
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

