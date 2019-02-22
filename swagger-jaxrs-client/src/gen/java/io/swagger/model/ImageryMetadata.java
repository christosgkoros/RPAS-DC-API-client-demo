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

public class ImageryMetadata  {
  
  @ApiModelProperty(example = "1508399808000000", required = true, value = "Timestamp of when the imagery was taken (microsec since 1970-01-01, as in STANAG 4609) ")
 /**
   * Timestamp of when the imagery was taken (microsec since 1970-01-01, as in STANAG 4609) 
  **/
  private Long timestamp = null;

  @ApiModelProperty(required = true, value = "Latitude of the frame center of the image (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) ")
 /**
   * Latitude of the frame center of the image (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
  **/
  private Float frameCenterLatitude = null;

  @ApiModelProperty(required = true, value = "Longitude of the frame center of the image (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) ")
 /**
   * Longitude of the frame center of the image (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
  **/
  private Float frameCenterLongitude = null;

  @ApiModelProperty(value = "Visual observations, or any other comment related to the image content. ")
 /**
   * Visual observations, or any other comment related to the image content. 
  **/
  private String comment = null;
 /**
   * Timestamp of when the imagery was taken (microsec since 1970-01-01, as in STANAG 4609) 
   * @return timestamp
  **/
  @JsonProperty("timestamp")
  public Long getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Long timestamp) {
    this.timestamp = timestamp;
  }

  public ImageryMetadata timestamp(Long timestamp) {
    this.timestamp = timestamp;
    return this;
  }

 /**
   * Latitude of the frame center of the image (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
   * @return frameCenterLatitude
  **/
  @JsonProperty("frame_center_latitude")
  public Float getFrameCenterLatitude() {
    return frameCenterLatitude;
  }

  public void setFrameCenterLatitude(Float frameCenterLatitude) {
    this.frameCenterLatitude = frameCenterLatitude;
  }

  public ImageryMetadata frameCenterLatitude(Float frameCenterLatitude) {
    this.frameCenterLatitude = frameCenterLatitude;
    return this;
  }

 /**
   * Longitude of the frame center of the image (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
   * @return frameCenterLongitude
  **/
  @JsonProperty("frame_center_longitude")
  public Float getFrameCenterLongitude() {
    return frameCenterLongitude;
  }

  public void setFrameCenterLongitude(Float frameCenterLongitude) {
    this.frameCenterLongitude = frameCenterLongitude;
  }

  public ImageryMetadata frameCenterLongitude(Float frameCenterLongitude) {
    this.frameCenterLongitude = frameCenterLongitude;
    return this;
  }

 /**
   * Visual observations, or any other comment related to the image content. 
   * @return comment
  **/
  @JsonProperty("comment")
  public String getComment() {
    return comment;
  }

  public void setComment(String comment) {
    this.comment = comment;
  }

  public ImageryMetadata comment(String comment) {
    this.comment = comment;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ImageryMetadata {\n");
    
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
    sb.append("    frameCenterLatitude: ").append(toIndentedString(frameCenterLatitude)).append("\n");
    sb.append("    frameCenterLongitude: ").append(toIndentedString(frameCenterLongitude)).append("\n");
    sb.append("    comment: ").append(toIndentedString(comment)).append("\n");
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

