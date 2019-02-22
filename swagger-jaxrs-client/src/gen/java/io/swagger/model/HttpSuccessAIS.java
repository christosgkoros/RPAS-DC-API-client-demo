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

public class HttpSuccessAIS  {
  
  @ApiModelProperty(required = true, value = "Always at true for success response")
 /**
   * Always at true for success response
  **/
  private Boolean success = null;

  @ApiModelProperty(required = true, value = "Number of received messages in the request")
 /**
   * Number of received messages in the request
  **/
  private Integer nbReceiveData = null;
 /**
   * Always at true for success response
   * @return success
  **/
  @JsonProperty("success")
  public Boolean isSuccess() {
    return success;
  }

  public void setSuccess(Boolean success) {
    this.success = success;
  }

  public HttpSuccessAIS success(Boolean success) {
    this.success = success;
    return this;
  }

 /**
   * Number of received messages in the request
   * @return nbReceiveData
  **/
  @JsonProperty("nb_receive_data")
  public Integer getNbReceiveData() {
    return nbReceiveData;
  }

  public void setNbReceiveData(Integer nbReceiveData) {
    this.nbReceiveData = nbReceiveData;
  }

  public HttpSuccessAIS nbReceiveData(Integer nbReceiveData) {
    this.nbReceiveData = nbReceiveData;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class HttpSuccessAIS {\n");
    
    sb.append("    success: ").append(toIndentedString(success)).append("\n");
    sb.append("    nbReceiveData: ").append(toIndentedString(nbReceiveData)).append("\n");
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

