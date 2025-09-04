package com.iplion.requestprocessor.model.response;

public record HttpErrorResponse(int code, String type, String message) {
}
