package com.collabboard.board_service.dto;

import lombok.Data;

@Data
public class CreateBoardRequestDTO {

    private String name;
//    private Long ownerId; // TEMP: later comes from JWT via gateway
}