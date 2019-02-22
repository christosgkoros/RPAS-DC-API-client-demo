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
  * Gas concentration value and accuracy (unit is ppm)
 **/
@ApiModel(description="Gas concentration value and accuracy (unit is ppm)")
public class ConcentrationDesc  {
  
  @ApiModelProperty(required = true, value = "")
  private BigDecimal value = null;

  @ApiModelProperty(required = true, value = "")
  private BigDecimal accuracy = null;
 /**
   * Get value
   * @return value
  **/
  @JsonProperty("value")
  public BigDecimal getValue() {
    return value;
  }

  public void setValue(BigDecimal value) {
    this.value = value;
  }

  public ConcentrationDesc value(BigDecimal value) {
    this.value = value;
    return this;
  }

 /**
   * Get accuracy
   * @return accuracy
  **/
  @JsonProperty("accuracy")
  public BigDecimal getAccuracy() {
    return accuracy;
  }

  public void setAccuracy(BigDecimal accuracy) {
    this.accuracy = accuracy;
  }

  public ConcentrationDesc accuracy(BigDecimal accuracy) {
    this.accuracy = accuracy;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ConcentrationDesc {\n");
    
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
    sb.append("    accuracy: ").append(toIndentedString(accuracy)).append("\n");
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

