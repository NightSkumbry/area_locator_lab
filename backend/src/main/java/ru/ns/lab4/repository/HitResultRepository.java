package ru.ns.lab4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.ns.lab4.model.HitResult;
import ru.ns.lab4.model.User;
import java.util.List;

@Repository
public interface HitResultRepository extends JpaRepository<HitResult, Long> {

    List<HitResult> findByUserOrderByCreationTimeDesc(User user);

    @Modifying
    @Query("DELETE FROM HitResult h WHERE h.id = :id AND h.user = :user")
    int deleteByIdAndUser(Long id, User user);

    @Modifying
    @Query("DELETE FROM HitResult h WHERE h.user = :user")
    void deleteAllByUser(User user);
}