package com.tttn.restful.controller;

import com.fasterxml.jackson.annotation.JsonView;
import com.tttn.restful.model.UserForVersion;
import com.tttn.restful.model.Views;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user-version")
public class UserVersionController {

    private final UserForVersion sampleUser = new UserForVersion(
            1L, "Bunny", "xyz@tothenew.com", "secret123"
    );

    // ############################
//    MIME Version
// ############################
    @GetMapping(value = "/mime", produces = "application/vnx.company.app-v1+json")
    @JsonView(Views.Basic.class)
    public UserForVersion getUserByMimeV1() {
        return sampleUser;
    }

    @GetMapping(value = "/mime", produces = "application/vnx.company.app-v2+json")
    @JsonView(Views.Enhanced.class)
    public UserForVersion getUserByMimeV2() {
        return sampleUser;
    }

// ############################
//    Request Parameter Version
// ############################

    @GetMapping(value = "/param", params = "version=1")
    @JsonView(Views.Basic.class)
    public UserForVersion getUserByParamV1() {
        return sampleUser;
    }

    @GetMapping(value = "/param", params = "version=2")
    @JsonView(Views.Enhanced.class)
    public UserForVersion getUserByParamV2() {
        return sampleUser;
    }


    // ############################
//   URI Versioning
// ############################
    @GetMapping("/v1/uri")
    @JsonView(Views.Basic.class)
    public UserForVersion getUserByUriV1() {
        return sampleUser;
    }

    @GetMapping("/v2/uri")
    @JsonView(Views.Enhanced.class)
    public UserForVersion getUserByUriV2() {
        return sampleUser;
    }

    // ############################
//   Custom Header Versioning
// ############################
    @GetMapping(value = "/header", headers = "X-API-VERSION=1")
    @JsonView(Views.Basic.class)
    public UserForVersion getUserByHeaderV1() {
        return sampleUser;
    }

    @GetMapping(value = "/header", headers = "X-API-VERSION=2")
    @JsonView(Views.Enhanced.class)
    public UserForVersion getUserByHeaderV2() {
        return sampleUser;
    }
}
