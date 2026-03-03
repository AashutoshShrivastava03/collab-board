package com.collabboard.board_service.service;

import com.collabboard.board_service.entity.Board;
import com.collabboard.board_service.exception.AccessDeniedException;
import com.collabboard.board_service.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardRepository boardRepository;

    // ✅ CREATE BOARD
    public Board createBoard(String name, Long ownerId) {

        Board board = Board.builder()
                .name(name)
                .ownerId(ownerId)
                .build();

        return boardRepository.save(board);
    }

    // ✅ GET ALL BOARDS OF A USER
    public List<Board> getBoardsByOwner(Long ownerId) {
        return boardRepository.findByOwnerId(ownerId);
    }

    // 🔐 AUTHORIZATION: GET BOARD ONLY IF OWNER
    public Board getBoardForOwner(Long boardId, Long ownerId) {
        return boardRepository.findByIdAndOwnerId(boardId, ownerId)
                .orElseThrow(() ->
                        new AccessDeniedException(
                                "You are not allowed to access this board"
                        )
                );
    }

    // 🔐 AUTHORIZATION: DELETE BOARD (OWNER ONLY)
    public void deleteBoard(Long boardId, Long ownerId) {
        Board board = getBoardForOwner(boardId, ownerId);
        boardRepository.delete(board);
    }

    // 🔐 AUTHORIZATION: UPDATE BOARD (OWNER ONLY)
    public Board updateBoard(Long boardId, Long ownerId, String newName) {

        Board board = getBoardForOwner(boardId, ownerId);

        board.setName(newName);

        return boardRepository.save(board);
    }
}