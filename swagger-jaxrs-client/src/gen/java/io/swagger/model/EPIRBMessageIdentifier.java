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

public class EPIRBMessageIdentifier  {
  
  @ApiModelProperty(required = true, value = "Code content in bits 37 to 39/40 of the Protocol Code (PC). See table A2 in Cospas-Sarsat C/S T.001 - Issue 4 documents ")
 /**
   * Code content in bits 37 to 39/40 of the Protocol Code (PC). See table A2 in Cospas-Sarsat C/S T.001 - Issue 4 documents 
  **/
  private Integer protocolCode = null;

  @ApiModelProperty(required = true, value = "Type of identifier as described in Cospas-Sarsat. Valid values are:   - mmsi   - callsign   - identifier   - national identifier ")
 /**
   * Type of identifier as described in Cospas-Sarsat. Valid values are:   - mmsi   - callsign   - identifier   - national identifier 
  **/
  private String typeId = null;

  @ApiModelProperty(required = true, value = "the id provided by the message")
 /**
   * the id provided by the message
  **/
  private String id = null;
 /**
   * Code content in bits 37 to 39/40 of the Protocol Code (PC). See table A2 in Cospas-Sarsat C/S T.001 - Issue 4 documents 
   * @return protocolCode
  **/
  @JsonProperty("protocol_code")
  public Integer getProtocolCode() {
    return protocolCode;
  }

  public void setProtocolCode(Integer protocolCode) {
    this.protocolCode = protocolCode;
  }

  public EPIRBMessageIdentifier protocolCode(Integer protocolCode) {
    this.protocolCode = protocolCode;
    return this;
  }

 /**
   * Type of identifier as described in Cospas-Sarsat. Valid values are:   - mmsi   - callsign   - identifier   - national identifier 
   * @return typeId
  **/
  @JsonProperty("type_id")
  public String getTypeId() {
    return typeId;
  }

  public void setTypeId(String typeId) {
    this.typeId = typeId;
  }

  public EPIRBMessageIdentifier typeId(String typeId) {
    this.typeId = typeId;
    return this;
  }

 /**
   * the id provided by the message
   * @return id
  **/
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public EPIRBMessageIdentifier id(String id) {
    this.id = id;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EPIRBMessageIdentifier {\n");
    
    sb.append("    protocolCode: ").append(toIndentedString(protocolCode)).append("\n");
    sb.append("    typeId: ").append(toIndentedString(typeId)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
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

