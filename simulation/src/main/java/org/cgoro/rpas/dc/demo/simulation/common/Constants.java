package org.cgoro.rpas.dc.demo.simulation.common;

public final class Constants {

    public static final String MEASUREMENTS = "measurements";

    public static final String AISDATA = "aisdata";

    public static final int WAYPOINT_STEP = 100;

    public static final float ALTITUDE = 20.10f;

    // m/s
    public static final Float GROUND_SPEED = 20f;

    public static final Float HEADING = 311.1f;

    public static final String AIS_MESSAGE_PAYLOAD = "\\c:%s*51\\!AIVDM,1,1,,B,177KQJ5000G?tO`K>RA1wUbN0TKH,0*5C";

    public static final String AIS_MESSAGES = "aismessages";

    public static final String COUNTRY_CODE_GR = "GR";

    public static final String EPIRB_MESSAGE_PAYLOAD = "VuaAQAIgIAllUlA=";

    private Constants() {
    }
}
