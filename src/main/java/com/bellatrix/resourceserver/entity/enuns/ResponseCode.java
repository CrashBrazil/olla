package com.bellatrix.resourceserver.entity.enuns;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ResponseCode {
    OK("200"),
    UNAUTHORIZED("401"),
    BADREQUEST("400");

    private final String ResponseCode;
}
