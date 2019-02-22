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

public class TokenSuccess  {
  
  @ApiModelProperty(required = true, value = "Always at true for success response")
 /**
   * Always at true for success response
  **/
  private Boolean success = null;

  @ApiModelProperty(required = true, value = "Json Web Token to be provided for secure request (in the Authorization header) ")
 /**
   * Json Web Token to be provided for secure request (in the Authorization header) 
  **/
  private String jwt = null;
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

  public TokenSuccess success(Boolean success) {
    this.success = success;
    return this;
  }

 /**
   * Json Web Token to be provided for secure request (in the Authorization header) 
   * @return jwt
  **/
  @JsonProperty("jwt")
  public String getJwt() {
    return jwt;
  }

  public void setJwt(String jwt) {
    this.jwt = jwt;
  }

  public TokenSuccess jwt(String jwt) {
    this.jwt = jwt;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TokenSuccess {\n");
    
    sb.append("    success: ").append(toIndentedString(success)).append("\n");
    sb.append("    jwt: ").append(toIndentedString(jwt)).append("\n");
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

