package com.dangyo.gpt.dto;


import lombok.Data;

import java.util.List;

@Data
public class GptResponseDto {
    private List<Choice> choices;

    @Data
    public static class Choice {
        private Message message;
    }

    @Data
    public static class Message {
        private String role;
        private String content;
    }
}
