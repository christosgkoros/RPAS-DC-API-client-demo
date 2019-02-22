package io.swagger.model;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModelProperty;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import com.fasterxml.jackson.annotation.JsonProperty;

public class DCStreamStatusSensors  {
  
  @ApiModelProperty(required = true, value = "Sensor name as referenced in RPAS-DC database ")
 /**
   * Sensor name as referenced in RPAS-DC database 
  **/
  private String name = null;

  @ApiModelProperty(required = true, value = "True if data is received for that sensor. ")
 /**
   * True if data is received for that sensor. 
  **/
  private Boolean receiveData = null;

  @ApiModelProperty(value = "Reception bandwidth of stream on the DataCenter side (in bits per seconds). Only provided for stream sensor (EO, IR, etc.). ")
 /**
   * Reception bandwidth of stream on the DataCenter side (in bits per seconds). Only provided for stream sensor (EO, IR, etc.). 
  **/
  private BigDecimal receptionBandwidth = null;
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

  public DCStreamStatusSensors name(String name) {
    this.name = name;
    return this;
  }

 /**
   * True if data is received for that sensor. 
   * @return receiveData
  **/
  @JsonProperty("receive_data")
  public Boolean isReceiveData() {
    return receiveData;
  }

  public void setReceiveData(Boolean receiveData) {
    this.receiveData = receiveData;
  }

  public DCStreamStatusSensors receiveData(Boolean receiveData) {
    this.receiveData = receiveData;
    return this;
  }

 /**
   * Reception bandwidth of stream on the DataCenter side (in bits per seconds). Only provided for stream sensor (EO, IR, etc.). 
   * @return receptionBandwidth
  **/
  @JsonProperty("reception_bandwidth")
  public BigDecimal getReceptionBandwidth() {
    return receptionBandwidth;
  }

  public void setReceptionBandwidth(BigDecimal receptionBandwidth) {
    this.receptionBandwidth = receptionBandwidth;
  }

  public DCStreamStatusSensors receptionBandwidth(BigDecimal receptionBandwidth) {
    this.receptionBandwidth = receptionBandwidth;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DCStreamStatusSensors {\n");
    
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    receiveData: ").append(toIndentedString(receiveData)).append("\n");
    sb.append("    receptionBandwidth: ").append(toIndentedString(receptionBandwidth)).append("\n");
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

