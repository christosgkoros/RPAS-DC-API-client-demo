package org.cgoro.rpas.dc.demo.simulation;

import io.swagger.api.ConfigApi;
import io.swagger.api.StatusApi;
import io.swagger.model.DCStreamStatus;
import io.swagger.model.MissionInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.stereotype.Controller
public class Controller {

    @Autowired
    private ConfigApi configApi;

    @Autowired
    private StatusApi statusApi;

    @GetMapping(value = "/missionInfo")
    public ResponseEntity missionInfo() {
        MissionInfo info;
        try {
            info = configApi.getMissionInfo();
        }  catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
        return ResponseEntity.ok(info);
    }

    @GetMapping(value = "/dcstreamstatus")
    public ResponseEntity dcstreamstatus() {
        DCStreamStatus dcStreamStatus;
        try {
            dcStreamStatus = statusApi.getDCStreamStatus();
        }
        catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
            }
        return ResponseEntity.ok(dcStreamStatus);
    }

}
