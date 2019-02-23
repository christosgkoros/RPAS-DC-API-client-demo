package org.cgoro.rpas.dc.demo.simulation;

import io.swagger.api.ConfigApi;
import io.swagger.model.MissionInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.stereotype.Controller
public class Controller {

    @Autowired
    private ConfigApi configApi;

    @GetMapping(value = "/missionInfo")
    public ResponseEntity missionInfo() {
        MissionInfo info;
        try {
            info = configApi.getMissionInfo();
        }  catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.ok(info);
    }

}
