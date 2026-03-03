package com.collabboard.board_service.controller;

import com.collabboard.board_service.dto.BoardResponseDTO;
import com.collabboard.board_service.dto.CreateBoardRequestDTO;
import com.collabboard.board_service.dto.UpdateBoardRequestDTO;
import com.collabboard.board_service.entity.Board;
import com.collabboard.board_service.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    // ✅ CREATE BOARD
    @PostMapping
    public BoardResponseDTO createBoard(
            @RequestBody CreateBoardRequestDTO request,
            @RequestHeader("X-User-Id") Long ownerId
    ) {
        Board board = boardService.createBoard(
                request.getName(),
                ownerId
        );

        return new BoardResponseDTO(
                board.getId(),
                board.getName(),
                board.getOwnerId()
        );
    }

    // ✅ GET MY BOARDS
    @GetMapping("/me")
    public List<BoardResponseDTO> myBoards(
            @RequestHeader("X-User-Id") Long ownerId
    ) {
        return boardService.getBoardsByOwner(ownerId)
                .stream()
                .map(board ->
                        new BoardResponseDTO(
                                board.getId(),
                                board.getName(),
                                board.getOwnerId()
                        )
                )
                .toList();
    }

    // Delete Board
    @DeleteMapping("/{boardId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBoard(
            @PathVariable Long boardId,
            @RequestHeader("X-User-Id") Long ownerId
    ) {
        boardService.deleteBoard(boardId, ownerId);
    }

    @PutMapping("/{id}")
    public BoardResponseDTO updateBoard(
            @PathVariable Long id,
            @RequestBody UpdateBoardRequestDTO request,
            @RequestHeader("X-User-Id") Long userId
    ) {

        Board board = boardService.updateBoard(
                id,
                userId,
                request.getName()
        );

        return new BoardResponseDTO(
                board.getId(),
                board.getName(),
                board.getOwnerId()
        );
    }

}