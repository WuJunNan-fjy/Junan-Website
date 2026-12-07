package com.junan.boot.module.message.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MessageStatusEnum {

    UNREAD(0, "unread"),
    READ(1, "read"),
    REPLIED(2, "replied"),
    DELETED(3, "deleted");

    private final Integer status;
    private final String description;

}
