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

public class MissionInfoRpasSensors  {
  
  @ApiModelProperty(required = true, value = "Sensor name as referenced in RPAS-DC database")
 /**
   * Sensor name as referenced in RPAS-DC database
  **/
  private String name = null;

  @ApiModelProperty(value = "URL to be used to send sensor stream with MPEG2TS protocol (STANAG 4609 interface) over UDP.  *streaming_address* is provided only for sensors that produce video stream (EO, IR, LIR, SAR, maritime radar, ...) ")
 /**
   * URL to be used to send sensor stream with MPEG2TS protocol (STANAG 4609 interface) over UDP.  *streaming_address* is provided only for sensors that produce video stream (EO, IR, LIR, SAR, maritime radar, ...) 
  **/
  private String streamingAddress = null;
 /**
   * Sensor name as referenced in RPAS-DC database
   * @return name
  **/
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public MissionInfoRpasSensors name(String name) {
    this.name = name;
    return this;
  }

 /**
   * URL to be used to send sensor stream with MPEG2TS protocol (STANAG 4609 interface) over UDP.  *streaming_address* is provided only for sensors that produce video stream (EO, IR, LIR, SAR, maritime radar, ...) 
   * @return streamingAddress
  **/
  @JsonProperty("streaming_address")
  public String getStreamingAddress() {
    return streamingAddress;
  }

  public void setStreamingAddress(String streamingAddress) {
    this.streamingAddress = streamingAddress;
  }

  public MissionInfoRpasSensors streamingAddress(String streamingAddress) {
    this.streamingAddress = streamingAddress;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MissionInfoRpasSensors {\n");
    
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    streamingAddress: ").append(toIndentedString(streamingAddress)).append("\n");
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

