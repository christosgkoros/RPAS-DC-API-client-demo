package io.swagger.model;

import io.swagger.model.MissionInfoRpasSensors;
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

public class MissionInfoRpas  {
  
  @ApiModelProperty(required = true, value = "RPAS name defined by the Service Provider")
 /**
   * RPAS name defined by the Service Provider
  **/
  private String name = null;

  @ApiModelProperty(required = true, value = "RPAS official CALLSIGN")
 /**
   * RPAS official CALLSIGN
  **/
  private String callsign = null;

  @ApiModelProperty(required = true, value = "RPAS code defined by EMSA")
 /**
   * RPAS code defined by EMSA
  **/
  private String emsaCode = null;

  @ApiModelProperty(required = true, value = "")
  private List<MissionInfoRpasSensors> sensors = new ArrayList<MissionInfoRpasSensors>();
 /**
   * RPAS name defined by the Service Provider
   * @return name
  **/
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public MissionInfoRpas name(String name) {
    this.name = name;
    return this;
  }

 /**
   * RPAS official CALLSIGN
   * @return callsign
  **/
  @JsonProperty("callsign")
  public String getCallsign() {
    return callsign;
  }

  public void setCallsign(String callsign) {
    this.callsign = callsign;
  }

  public MissionInfoRpas callsign(String callsign) {
    this.callsign = callsign;
    return this;
  }

 /**
   * RPAS code defined by EMSA
   * @return emsaCode
  **/
  @JsonProperty("emsa_code")
  public String getEmsaCode() {
    return emsaCode;
  }

  public void setEmsaCode(String emsaCode) {
    this.emsaCode = emsaCode;
  }

  public MissionInfoRpas emsaCode(String emsaCode) {
    this.emsaCode = emsaCode;
    return this;
  }

 /**
   * Get sensors
   * @return sensors
  **/
  @JsonProperty("sensors")
  public List<MissionInfoRpasSensors> getSensors() {
    return sensors;
  }

  public void setSensors(List<MissionInfoRpasSensors> sensors) {
    this.sensors = sensors;
  }

  public MissionInfoRpas sensors(List<MissionInfoRpasSensors> sensors) {
    this.sensors = sensors;
    return this;
  }

  public MissionInfoRpas addSensorsItem(MissionInfoRpasSensors sensorsItem) {
    this.sensors.add(sensorsItem);
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MissionInfoRpas {\n");
    
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    callsign: ").append(toIndentedString(callsign)).append("\n");
    sb.append("    emsaCode: ").append(toIndentedString(emsaCode)).append("\n");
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

