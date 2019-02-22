package org.cgoro.rpas.dc.demo.simulation;

import io.swagger.api.ConfigApi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@org.springframework.stereotype.Controller
@RequestMapping(value = "/proxy")
public class Controller {

    @Autowired
    ConfigApi configApi;

    @GetMapping(value = "/missionInfo")
    public ResponseEntity missionInfo() {
        try {
            configApi.getMissionInfo();
        }  catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.ok().build();
    }

}
