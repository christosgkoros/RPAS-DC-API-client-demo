package io.swagger.model;

import io.swagger.model.EPIRBMessageIdentifier;

import io.swagger.annotations.ApiModelProperty;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import com.fasterxml.jackson.annotation.JsonProperty;

public class EPIRBMessage  {
  
  @ApiModelProperty(example = "1508399808000000", required = true, value = "Timestamp of reception date of the message (microsec since 1970-01-01, as in STANAG 4609) ")
 /**
   * Timestamp of reception date of the message (microsec since 1970-01-01, as in STANAG 4609) 
  **/
  private Long receptionDate = null;

  @ApiModelProperty(required = true, value = "Decoded country code provided by the message")
 /**
   * Decoded country code provided by the message
  **/
  private String country = null;

  @ApiModelProperty(required = true, value = "")
  private EPIRBMessageIdentifier identifier = null;

  @ApiModelProperty(example = "6.123456", required = true, value = "Latitude provided by the message (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) ")
 /**
   * Latitude provided by the message (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
  **/
  private Float latitude = null;

  @ApiModelProperty(example = "-7.123456", required = true, value = "Longitude provided by the message (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) ")
 /**
   * Longitude provided by the message (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
  **/
  private Float longitude = null;

  @ApiModelProperty(value = "Raw binary message base64 encoded ")
 /**
   * Raw binary message base64 encoded 
  **/
  private String rawPayload = null;
 /**
   * Timestamp of reception date of the message (microsec since 1970-01-01, as in STANAG 4609) 
   * @return receptionDate
  **/
  @JsonProperty("reception_date")
  public Long getReceptionDate() {
    return receptionDate;
  }

  public void setReceptionDate(Long receptionDate) {
    this.receptionDate = receptionDate;
  }

  public EPIRBMessage receptionDate(Long receptionDate) {
    this.receptionDate = receptionDate;
    return this;
  }

 /**
   * Decoded country code provided by the message
   * @return country
  **/
  @JsonProperty("country")
  public String getCountry() {
    return country;
  }

  public void setCountry(String country) {
    this.country = country;
  }

  public EPIRBMessage country(String country) {
    this.country = country;
    return this;
  }

 /**
   * Get identifier
   * @return identifier
  **/
  @JsonProperty("identifier")
  public EPIRBMessageIdentifier getIdentifier() {
    return identifier;
  }

  public void setIdentifier(EPIRBMessageIdentifier identifier) {
    this.identifier = identifier;
  }

  public EPIRBMessage identifier(EPIRBMessageIdentifier identifier) {
    this.identifier = identifier;
    return this;
  }

 /**
   * Latitude provided by the message (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
   * @return latitude
  **/
  @JsonProperty("latitude")
  public Float getLatitude() {
    return latitude;
  }

  public void setLatitude(Float latitude) {
    this.latitude = latitude;
  }

  public EPIRBMessage latitude(Float latitude) {
    this.latitude = latitude;
    return this;
  }

 /**
   * Longitude provided by the message (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
   * @return longitude
  **/
  @JsonProperty("longitude")
  public Float getLongitude() {
    return longitude;
  }

  public void setLongitude(Float longitude) {
    this.longitude = longitude;
  }

  public EPIRBMessage longitude(Float longitude) {
    this.longitude = longitude;
    return this;
  }

 /**
   * Raw binary message base64 encoded 
   * @return rawPayload
  **/
  @JsonProperty("raw_payload")
  public String getRawPayload() {
    return rawPayload;
  }

  public void setRawPayload(String rawPayload) {
    this.rawPayload = rawPayload;
  }

  public EPIRBMessage rawPayload(String rawPayload) {
    this.rawPayload = rawPayload;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EPIRBMessage {\n");
    
    sb.append("    receptionDate: ").append(toIndentedString(receptionDate)).append("\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    identifier: ").append(toIndentedString(identifier)).append("\n");
    sb.append("    latitude: ").append(toIndentedString(latitude)).append("\n");
    sb.append("    longitude: ").append(toIndentedString(longitude)).append("\n");
    sb.append("    rawPayload: ").append(toIndentedString(rawPayload)).append("\n");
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

