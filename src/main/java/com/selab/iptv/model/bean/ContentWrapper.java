package com.selab.iptv.model.bean;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ContentWrapper<T> {
    private T content;
    private String contentType;
}
