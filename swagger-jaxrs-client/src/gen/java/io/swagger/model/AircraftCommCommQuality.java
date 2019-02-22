package io.swagger.model;

import io.swagger.annotations.ApiModel;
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

/**
  * Parameters that are usually taken as indicators to quantify the quality of a radio link 
 **/
@ApiModel(description="Parameters that are usually taken as indicators to quantify the quality of a radio link ")
public class AircraftCommCommQuality  {
  
  @ApiModelProperty(required = true, value = "Signal strength - carrier-to-noise-density ratio (C/N0) is the ratio of the carrier C to the noise power density N0, expressed in dB-Hz ")
 /**
   * Signal strength - carrier-to-noise-density ratio (C/N0) is the ratio of the carrier C to the noise power density N0, expressed in dB-Hz 
  **/
  private BigDecimal cN0 = null;

  @ApiModelProperty(required = true, value = "BER ")
 /**
   * BER 
  **/
  private BigDecimal BER = null;

  @ApiModelProperty(required = true, value = "Packet Reception Rate (PRR), number of packets successfully received, taking into account also the network capacity ")
 /**
   * Packet Reception Rate (PRR), number of packets successfully received, taking into account also the network capacity 
  **/
  private BigDecimal PRR = null;

  @ApiModelProperty(required = true, value = "Latency in ms ")
 /**
   * Latency in ms 
  **/
  private BigDecimal latency = null;
 /**
   * Signal strength - carrier-to-noise-density ratio (C/N0) is the ratio of the carrier C to the noise power density N0, expressed in dB-Hz 
   * @return cN0
  **/
  @JsonProperty("c_n0")
  public BigDecimal getCN0() {
    return cN0;
  }

  public void setCN0(BigDecimal cN0) {
    this.cN0 = cN0;
  }

  public AircraftCommCommQuality cN0(BigDecimal cN0) {
    this.cN0 = cN0;
    return this;
  }

 /**
   * BER 
   * @return BER
  **/
  @JsonProperty("BER")
  public BigDecimal getBER() {
    return BER;
  }

  public void setBER(BigDecimal BER) {
    this.BER = BER;
  }

  public AircraftCommCommQuality BER(BigDecimal BER) {
    this.BER = BER;
    return this;
  }

 /**
   * Packet Reception Rate (PRR), number of packets successfully received, taking into account also the network capacity 
   * @return PRR
  **/
  @JsonProperty("PRR")
  public BigDecimal getPRR() {
    return PRR;
  }

  public void setPRR(BigDecimal PRR) {
    this.PRR = PRR;
  }

  public AircraftCommCommQuality PRR(BigDecimal PRR) {
    this.PRR = PRR;
    return this;
  }

 /**
   * Latency in ms 
   * @return latency
  **/
  @JsonProperty("latency")
  public BigDecimal getLatency() {
    return latency;
  }

  public void setLatency(BigDecimal latency) {
    this.latency = latency;
  }

  public AircraftCommCommQuality latency(BigDecimal latency) {
    this.latency = latency;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AircraftCommCommQuality {\n");
    
    sb.append("    cN0: ").append(toIndentedString(cN0)).append("\n");
    sb.append("    BER: ").append(toIndentedString(BER)).append("\n");
    sb.append("    PRR: ").append(toIndentedString(PRR)).append("\n");
    sb.append("    latency: ").append(toIndentedString(latency)).append("\n");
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

