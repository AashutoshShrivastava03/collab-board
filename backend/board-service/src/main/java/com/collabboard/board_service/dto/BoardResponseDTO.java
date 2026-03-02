package com.collabboard.board_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BoardResponseDTO {

    private Long id;
    private String name;
    private Long ownerId;
}