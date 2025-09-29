package com.sonda.mastercard.api.apiposandroidsuite.payload.response;

public class MessageResponse {

    public MessageResponse(String message, String codeResponse) {
        this.messageResponse = message;
        this.codeResponse = codeResponse;
    }
    private String messageResponse;
    private String codeResponse;

    public MessageResponse(String message) {
        this.messageResponse = message;
    }

    public String getMessageResponse() {
        return messageResponse;
    }

    public void setMessageResponse(String messageResponse) {
        this.messageResponse = messageResponse;
    }

    public String getCodeResponse() {
        return codeResponse;
    }

    public void setCodeResponse(String codeResponse) {
        this.codeResponse = codeResponse;
    }
}
