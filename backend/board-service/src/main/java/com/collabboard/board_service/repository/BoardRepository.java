package com.collabboard.board_service.repository;

import com.collabboard.board_service.entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BoardRepository extends JpaRepository<Board, Long> {

    // ✅ Used by getBoardsByOwner()
    List<Board> findByOwnerId(Long ownerId);

    // ✅ Used for authorization (owner-only access)
    Optional<Board> findByIdAndOwnerId(Long id, Long ownerId);
}