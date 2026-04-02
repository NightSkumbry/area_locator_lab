package ru.ns.lab4.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import ru.ns.lab4.dto.request.ClickResultRequest;
import ru.ns.lab4.dto.request.HitResultRequest;
import ru.ns.lab4.dto.response.HitResultResponse;
import ru.ns.lab4.model.User;
import ru.ns.lab4.service.HitResultService;
import ru.ns.lab4.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/hits")
@RequiredArgsConstructor
@Slf4j
public class AreaController {

    private final HitResultService hitResultService;
    private final UserService userService;

    @PostMapping
    public ResponseEntity<HitResultResponse> addHit(
            @RequestBody @Valid HitResultRequest request,
            @AuthenticationPrincipal String username) {

        log.info("Add hit request received for user: {}", username);
        User user = userService.findByUsername(username);
        HitResultResponse response = hitResultService.saveHit(request, user);
        log.info("Hit added successfully for user: {}", username);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/click")
    public ResponseEntity<HitResultResponse> addClick(
            @RequestBody @Valid ClickResultRequest request,
            @AuthenticationPrincipal String username) {

        log.info("Add click request received for user: {}", username);
        User user = userService.findByUsername(username);
        HitResultResponse response = hitResultService.saveClick(request, user);
        log.info("Click added successfully for user: {}", username);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<HitResultResponse>> getAllHits(
            @AuthenticationPrincipal String username) {

        log.info("Get all hits request received for user: {}", username);
        User user = userService.findByUsername(username);
        List<HitResultResponse> responses = hitResultService.getAllHits(user);
        log.info("Retrieved {} hits for user: {}", responses.size(), username);
        return ResponseEntity.ok(responses);
    }

    @Deprecated
    @GetMapping("/{r}")
    public ResponseEntity<List<HitResultResponse>> getRHits(
            @PathVariable Double r,
            @AuthenticationPrincipal String username) {

        log.info("Get R={} hits request received for user: {}", r, username);
        User user = userService.findByUsername(username);
        List<HitResultResponse> responses = hitResultService.getRHits(user, r);
        log.info("Retrieved {} hits for user: {}", responses.size(), username);
        return ResponseEntity.ok(responses);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHit(
            @PathVariable Long id,
            @AuthenticationPrincipal String username) {

        log.info("Delete hit request received for user: {}, hit id: {}", username, id);
        User user = userService.findByUsername(username);
        hitResultService.deleteHit(id, user);
        log.info("Hit deleted successfully for user: {}, hit id: {}", username, id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllHits(
            @AuthenticationPrincipal String username) {

        log.info("Delete all hits request received for user: {}", username);
        User user = userService.findByUsername(username);
        hitResultService.deleteAllHits(user);
        log.info("All hits deleted successfully for user: {}", username);
        return ResponseEntity.noContent().build();
    }
}