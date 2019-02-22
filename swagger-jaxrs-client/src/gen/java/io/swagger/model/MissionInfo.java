package io.swagger.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.Objects;

/**
 * MissionInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2019-02-11T20:20:43.693Z")

public class MissionInfo   {
    @JsonProperty("name")
    private String name = null;

    @JsonProperty("abstract")
    private String _abstract = null;

    @JsonProperty("emsa_id")
    private String emsaId = null;

    @JsonProperty("comment")
    private String comment = null;

    /**
     * Current status of the mission
     */
    public enum StatusEnum {
        PLANNED("Planned"),

        ONGOING("Ongoing"),

        CANCELED("Canceled"),

        ABORTED("Aborted"),

        FINISHED("Finished"),

        ARCHIVED("Archived");

        private String value;

        StatusEnum(String value) {
            this.value = value;
        }

        @Override
        @JsonValue
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static StatusEnum fromValue(String text) {
            for (StatusEnum b : StatusEnum.values()) {
                if (String.valueOf(b.value).equals(text)) {
                    return b;
                }
            }
            return null;
        }
    }

    @JsonProperty("status")
    private StatusEnum status = null;

    @JsonProperty("start_datetime")
    private Date startDatetime = null;

    @JsonProperty("end_datetime")
    private Date endDatetime = null;

    @JsonProperty("rpas")
    private MissionInfoRpas rpas = null;

    @JsonProperty("chat_room_name")
    private String chatRoomName = null;

    @JsonProperty("ftp_url")
    private String ftpUrl = null;

    public MissionInfo name(String name) {
        this.name = name;
        return this;
    }

    /**
     * Name of the mission
     * @return name
     **/
    @ApiModelProperty(required = true, value = "Name of the mission")
    @NotNull


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MissionInfo _abstract(String _abstract) {
        this._abstract = _abstract;
        return this;
    }

    /**
     * Description of the mission (purpose, etc.)
     * @return _abstract
     **/
    @ApiModelProperty(required = true, value = "Description of the mission (purpose, etc.)")
    @NotNull


    public String getAbstract() {
        return _abstract;
    }

    public void setAbstract(String _abstract) {
        this._abstract = _abstract;
    }

    public MissionInfo emsaId(String emsaId) {
        this.emsaId = emsaId;
        return this;
    }

    /**
     * Get emsaId
     * @return emsaId
     **/
    @ApiModelProperty(required = true, value = "")
    @NotNull


    public String getEmsaId() {
        return emsaId;
    }

    public void setEmsaId(String emsaId) {
        this.emsaId = emsaId;
    }

    public MissionInfo comment(String comment) {
        this.comment = comment;
        return this;
    }

    /**
     * Comment about the mission
     * @return comment
     **/
    @ApiModelProperty(value = "Comment about the mission")


    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public MissionInfo status(StatusEnum status) {
        this.status = status;
        return this;
    }

    /**
     * Current status of the mission
     * @return status
     **/
    @ApiModelProperty(required = true, value = "Current status of the mission")
    @NotNull


    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public MissionInfo startDatetime(Date startDatetime) {
        this.startDatetime = startDatetime;
        return this;
    }

    /**
     * Start date of the mission
     * @return startDatetime
     **/
    @ApiModelProperty(required = true, value = "Start date of the mission")
    @NotNull

    @Valid

    public Date getStartDatetime() {
        return startDatetime;
    }

    public void setStartDatetime(Date startDatetime) {
        this.startDatetime = startDatetime;
    }

    public MissionInfo endDatetime(Date endDatetime) {
        this.endDatetime = endDatetime;
        return this;
    }

    /**
     * Planned end date of the mission
     * @return endDatetime
     **/
    @ApiModelProperty(required = true, value = "Planned end date of the mission")
    @NotNull

    @Valid

    public Date getEndDatetime() {
        return endDatetime;
    }

    public void setEndDatetime(Date endDatetime) {
        this.endDatetime = endDatetime;
    }

    public MissionInfo rpas(MissionInfoRpas rpas) {
        this.rpas = rpas;
        return this;
    }

    /**
     * Get rpas
     * @return rpas
     **/
    @ApiModelProperty(required = true, value = "")
    @NotNull

    @Valid

    public MissionInfoRpas getRpas() {
        return rpas;
    }

    public void setRpas(MissionInfoRpas rpas) {
        this.rpas = rpas;
    }

    public MissionInfo chatRoomName(String chatRoomName) {
        this.chatRoomName = chatRoomName;
        return this;
    }

    /**
     * Get chatRoomName
     * @return chatRoomName
     **/
    @ApiModelProperty(required = true, value = "")
    @NotNull


    public String getChatRoomName() {
        return chatRoomName;
    }

    public void setChatRoomName(String chatRoomName) {
        this.chatRoomName = chatRoomName;
    }

    public MissionInfo ftpUrl(String ftpUrl) {
        this.ftpUrl = ftpUrl;
        return this;
    }

    /**
     * Get ftpUrl
     * @return ftpUrl
     **/
    @ApiModelProperty(required = true, value = "")
    @NotNull


    public String getFtpUrl() {
        return ftpUrl;
    }

    public void setFtpUrl(String ftpUrl) {
        this.ftpUrl = ftpUrl;
    }


    @Override
    public boolean equals(java.lang.Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MissionInfo missionInfo = (MissionInfo) o;
        return Objects.equals(this.name, missionInfo.name) &&
                Objects.equals(this._abstract, missionInfo._abstract) &&
                Objects.equals(this.emsaId, missionInfo.emsaId) &&
                Objects.equals(this.comment, missionInfo.comment) &&
                Objects.equals(this.status, missionInfo.status) &&
                Objects.equals(this.startDatetime, missionInfo.startDatetime) &&
                Objects.equals(this.endDatetime, missionInfo.endDatetime) &&
                Objects.equals(this.rpas, missionInfo.rpas) &&
                Objects.equals(this.chatRoomName, missionInfo.chatRoomName) &&
                Objects.equals(this.ftpUrl, missionInfo.ftpUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, _abstract, emsaId, comment, status, startDatetime, endDatetime, rpas, chatRoomName, ftpUrl);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MissionInfo {\n");

        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    _abstract: ").append(toIndentedString(_abstract)).append("\n");
        sb.append("    emsaId: ").append(toIndentedString(emsaId)).append("\n");
        sb.append("    comment: ").append(toIndentedString(comment)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    startDatetime: ").append(toIndentedString(startDatetime)).append("\n");
        sb.append("    endDatetime: ").append(toIndentedString(endDatetime)).append("\n");
        sb.append("    rpas: ").append(toIndentedString(rpas)).append("\n");
        sb.append("    chatRoomName: ").append(toIndentedString(chatRoomName)).append("\n");
        sb.append("    ftpUrl: ").append(toIndentedString(ftpUrl)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(java.lang.Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}

