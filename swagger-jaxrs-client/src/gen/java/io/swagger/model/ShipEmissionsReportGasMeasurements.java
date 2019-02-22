package io.swagger.model;

import io.swagger.annotations.ApiModel;
import io.swagger.model.ConcentrationDesc;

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
  * A set of gas measurements linked with Emissions Report calculations: SO2, CO2, NO and NO2. 
 **/
@ApiModel(description="A set of gas measurements linked with Emissions Report calculations: SO2, CO2, NO and NO2. ")
public class ShipEmissionsReportGasMeasurements  {
  
  @ApiModelProperty(required = true, value = "")
  private ConcentrationDesc so2 = null;

  @ApiModelProperty(required = true, value = "")
  private ConcentrationDesc co2 = null;

  @ApiModelProperty(required = true, value = "")
  private ConcentrationDesc NO = null;

  @ApiModelProperty(required = true, value = "")
  private ConcentrationDesc no2 = null;
 /**
   * Get so2
   * @return so2
  **/
  @JsonProperty("SO2")
  public ConcentrationDesc getSo2() {
    return so2;
  }

  public void setSo2(ConcentrationDesc so2) {
    this.so2 = so2;
  }

  public ShipEmissionsReportGasMeasurements so2(ConcentrationDesc so2) {
    this.so2 = so2;
    return this;
  }

 /**
   * Get co2
   * @return co2
  **/
  @JsonProperty("CO2")
  public ConcentrationDesc getCo2() {
    return co2;
  }

  public void setCo2(ConcentrationDesc co2) {
    this.co2 = co2;
  }

  public ShipEmissionsReportGasMeasurements co2(ConcentrationDesc co2) {
    this.co2 = co2;
    return this;
  }

 /**
   * Get NO
   * @return NO
  **/
  @JsonProperty("NO")
  public ConcentrationDesc getNO() {
    return NO;
  }

  public void setNO(ConcentrationDesc NO) {
    this.NO = NO;
  }

  public ShipEmissionsReportGasMeasurements NO(ConcentrationDesc NO) {
    this.NO = NO;
    return this;
  }

 /**
   * Get no2
   * @return no2
  **/
  @JsonProperty("NO2")
  public ConcentrationDesc getNo2() {
    return no2;
  }

  public void setNo2(ConcentrationDesc no2) {
    this.no2 = no2;
  }

  public ShipEmissionsReportGasMeasurements no2(ConcentrationDesc no2) {
    this.no2 = no2;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ShipEmissionsReportGasMeasurements {\n");
    
    sb.append("    so2: ").append(toIndentedString(so2)).append("\n");
    sb.append("    co2: ").append(toIndentedString(co2)).append("\n");
    sb.append("    NO: ").append(toIndentedString(NO)).append("\n");
    sb.append("    no2: ").append(toIndentedString(no2)).append("\n");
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

