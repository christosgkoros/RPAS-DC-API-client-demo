package io.swagger.model;

import io.swagger.annotations.ApiModel;
import io.swagger.model.WayPoint;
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

/**
  * A collection of waypoints (lon/lat/alt) with ID and description which are ordered sequentially.  An activated property with the following possible values:   1. an ID of one of waypoints part of the flight plan   2. a discrete navigation point (lon/lat/alt) in a list   3. null if no waypoint is active (hold flight or manual) 
 **/
@ApiModel(description="A collection of waypoints (lon/lat/alt) with ID and description which are ordered sequentially.  An activated property with the following possible values:   1. an ID of one of waypoints part of the flight plan   2. a discrete navigation point (lon/lat/alt) in a list   3. null if no waypoint is active (hold flight or manual) ")
public class AircraftPlan  {
  
  @ApiModelProperty(example = "1508399808000000", required = true, value = "Timestamp of the definition of the new aircraft plan (microsec since 1970-01-01, as in STANAG 4609) ")
 /**
   * Timestamp of the definition of the new aircraft plan (microsec since 1970-01-01, as in STANAG 4609) 
  **/
  private Long timestamp = null;

  @ApiModelProperty(required = true, value = "Ordered list of waypoints")
 /**
   * Ordered list of waypoints
  **/
  private List<WayPoint> waypoints = new ArrayList<WayPoint>();

  @ApiModelProperty(example = "", required = true, value = "A activated property with the following possible values:   1. an ID of one of waypoints part of the flight plan   2. an discrete navigation point (lon/lat/alt) in a list   3. null if no waypoint is active (hold flight or manual) ")
 /**
   * A activated property with the following possible values:   1. an ID of one of waypoints part of the flight plan   2. an discrete navigation point (lon/lat/alt) in a list   3. null if no waypoint is active (hold flight or manual) 
  **/
  private String activated = null;
 /**
   * Timestamp of the definition of the new aircraft plan (microsec since 1970-01-01, as in STANAG 4609) 
   * @return timestamp
  **/
  @JsonProperty("timestamp")
  public Long getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Long timestamp) {
    this.timestamp = timestamp;
  }

  public AircraftPlan timestamp(Long timestamp) {
    this.timestamp = timestamp;
    return this;
  }

 /**
   * Ordered list of waypoints
   * @return waypoints
  **/
  @JsonProperty("waypoints")
  public List<WayPoint> getWaypoints() {
    return waypoints;
  }

  public void setWaypoints(List<WayPoint> waypoints) {
    this.waypoints = waypoints;
  }

  public AircraftPlan waypoints(List<WayPoint> waypoints) {
    this.waypoints = waypoints;
    return this;
  }

  public AircraftPlan addWaypointsItem(WayPoint waypointsItem) {
    this.waypoints.add(waypointsItem);
    return this;
  }

 /**
   * A activated property with the following possible values:   1. an ID of one of waypoints part of the flight plan   2. an discrete navigation point (lon/lat/alt) in a list   3. null if no waypoint is active (hold flight or manual) 
   * @return activated
  **/
  @JsonProperty("activated")
  public String getActivated() {
    return activated;
  }

  public void setActivated(String activated) {
    this.activated = activated;
  }

  public AircraftPlan activated(String activated) {
    this.activated = activated;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AircraftPlan {\n");
    
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
    sb.append("    waypoints: ").append(toIndentedString(waypoints)).append("\n");
    sb.append("    activated: ").append(toIndentedString(activated)).append("\n");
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

