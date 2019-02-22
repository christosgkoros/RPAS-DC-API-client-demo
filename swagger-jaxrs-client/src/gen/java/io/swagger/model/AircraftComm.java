package io.swagger.model;

import io.swagger.annotations.ApiModel;
import io.swagger.model.AircraftCommCommQuality;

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
  * The aircraft communication status
 **/
@ApiModel(description="The aircraft communication status")
public class AircraftComm  {
  
  @ApiModelProperty(example = "1508399808000000", required = true, value = "Timestamp of communication status (microsec since 1970-01-01, as in STANAG 4609) ")
 /**
   * Timestamp of communication status (microsec since 1970-01-01, as in STANAG 4609) 
  **/
  private Long timestamp = null;


@XmlType(name="CommTypeEnum")
@XmlEnum(String.class)
public enum CommTypeEnum {

@XmlEnumValue("RADIO") RADIO(String.valueOf("RADIO")), @XmlEnumValue("SATCOM") SATCOM(String.valueOf("SATCOM"));


    private String value;

    CommTypeEnum (String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    public static CommTypeEnum fromValue(String v) {
        for (CommTypeEnum b : CommTypeEnum.values()) {
            if (String.valueOf(b.value).equals(v)) {
                return b;
            }
        }
        return null;
    }
}

  @ApiModelProperty(required = true, value = "")
  private CommTypeEnum commType = null;

  @ApiModelProperty(value = "")
  private AircraftCommCommQuality commQuality = null;
 /**
   * Timestamp of communication status (microsec since 1970-01-01, as in STANAG 4609) 
   * @return timestamp
  **/
  @JsonProperty("timestamp")
  public Long getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Long timestamp) {
    this.timestamp = timestamp;
  }

  public AircraftComm timestamp(Long timestamp) {
    this.timestamp = timestamp;
    return this;
  }

 /**
   * Get commType
   * @return commType
  **/
  @JsonProperty("comm_type")
  public String getCommType() {
    if (commType == null) {
      return null;
    }
    return commType.value();
  }

  public void setCommType(CommTypeEnum commType) {
    this.commType = commType;
  }

  public AircraftComm commType(CommTypeEnum commType) {
    this.commType = commType;
    return this;
  }

 /**
   * Get commQuality
   * @return commQuality
  **/
  @JsonProperty("comm_quality")
  public AircraftCommCommQuality getCommQuality() {
    return commQuality;
  }

  public void setCommQuality(AircraftCommCommQuality commQuality) {
    this.commQuality = commQuality;
  }

  public AircraftComm commQuality(AircraftCommCommQuality commQuality) {
    this.commQuality = commQuality;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AircraftComm {\n");
    
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
    sb.append("    commType: ").append(toIndentedString(commType)).append("\n");
    sb.append("    commQuality: ").append(toIndentedString(commQuality)).append("\n");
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

