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
  * A set of info related to the vessel identification, e.g. IMO, MMSI, Ship name and/or Call Sign 
 **/
@ApiModel(description="A set of info related to the vessel identification, e.g. IMO, MMSI, Ship name and/or Call Sign ")
public class ShipEmissionsReportVesselInformation  {
  
  @ApiModelProperty(required = true, value = "Vessel IMO ")
 /**
   * Vessel IMO 
  **/
  private Integer imo = null;

  @ApiModelProperty(required = true, value = "Vessel MMSI ")
 /**
   * Vessel MMSI 
  **/
  private Integer mmsi = null;

  @ApiModelProperty(value = "Vessel name ")
 /**
   * Vessel name 
  **/
  private String name = null;

  @ApiModelProperty(required = true, value = "Vessel callsign ")
 /**
   * Vessel callsign 
  **/
  private String callsign = null;

  @ApiModelProperty(example = "PT", required = true, value = "Vessel country, must use the ISO-3166 Two Letter coding method ")
 /**
   * Vessel country, must use the ISO-3166 Two Letter coding method 
  **/
  private String flag = null;
 /**
   * Vessel IMO 
   * @return imo
  **/
  @JsonProperty("imo")
  public Integer getImo() {
    return imo;
  }

  public void setImo(Integer imo) {
    this.imo = imo;
  }

  public ShipEmissionsReportVesselInformation imo(Integer imo) {
    this.imo = imo;
    return this;
  }

 /**
   * Vessel MMSI 
   * @return mmsi
  **/
  @JsonProperty("mmsi")
  public Integer getMmsi() {
    return mmsi;
  }

  public void setMmsi(Integer mmsi) {
    this.mmsi = mmsi;
  }

  public ShipEmissionsReportVesselInformation mmsi(Integer mmsi) {
    this.mmsi = mmsi;
    return this;
  }

 /**
   * Vessel name 
   * @return name
  **/
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public ShipEmissionsReportVesselInformation name(String name) {
    this.name = name;
    return this;
  }

 /**
   * Vessel callsign 
   * @return callsign
  **/
  @JsonProperty("callsign")
  public String getCallsign() {
    return callsign;
  }

  public void setCallsign(String callsign) {
    this.callsign = callsign;
  }

  public ShipEmissionsReportVesselInformation callsign(String callsign) {
    this.callsign = callsign;
    return this;
  }

 /**
   * Vessel country, must use the ISO-3166 Two Letter coding method 
   * @return flag
  **/
  @JsonProperty("flag")
  public String getFlag() {
    return flag;
  }

  public void setFlag(String flag) {
    this.flag = flag;
  }

  public ShipEmissionsReportVesselInformation flag(String flag) {
    this.flag = flag;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ShipEmissionsReportVesselInformation {\n");
    
    sb.append("    imo: ").append(toIndentedString(imo)).append("\n");
    sb.append("    mmsi: ").append(toIndentedString(mmsi)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    callsign: ").append(toIndentedString(callsign)).append("\n");
    sb.append("    flag: ").append(toIndentedString(flag)).append("\n");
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

