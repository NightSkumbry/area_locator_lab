package ru.ns.lab4.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ru.ns.lab4.dto.request.ClickResultRequest;
import ru.ns.lab4.dto.request.HitResultRequest;
import ru.ns.lab4.dto.response.HitResultResponse;
import ru.ns.lab4.model.HitResult;
import ru.ns.lab4.model.User;
import ru.ns.lab4.repository.HitResultRepository;
import ru.ns.lab4.service.areaLegacy.abs.IArea;
import ru.ns.lab4.service.areaLegacy.variant.Var5236_lab4;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class HitResultService {
    private final IArea varArea = new Var5236_lab4();

    private final HitResultRepository hitResultRepository;

    public HitResultResponse saveHit(HitResultRequest request, User user) {
        boolean hit = varArea.checkHit(request.getX(), request.getY(), request.getR());

        HitResult result = new HitResult();
        result.setX(request.getX());
        result.setY(request.getY());
        result.setR(request.getR().intValue());
        result.setHit(hit);
        result.setUser(user);

        HitResult saved = hitResultRepository.save(result);
        return toResponse(saved);
    }

    public HitResultResponse saveClick(ClickResultRequest request, User user) {
        boolean hit = varArea.checkHit(request.getX(), request.getY(), request.getR());

        HitResult result = new HitResult();
        result.setX(request.getX());
        result.setY(request.getY());
        result.setR(request.getR().intValue());
        result.setHit(hit);
        result.setUser(user);

        HitResult saved = hitResultRepository.save(result);
        return toResponse(saved);
    }

    public List<HitResultResponse> getAllHits(User user) {
        return hitResultRepository.findByUserOrderByCreationTimeDesc(user)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<HitResultResponse> getRHits(User user, double r) {
        return hitResultRepository.findByUserOrderByCreationTimeDesc(user)
                .stream()
                .map(this::toResponse)
                .map(response -> {
                    return new HitResultResponse(
                        response.getId(),
                        response.getX(),
                        response.getY(),
                        response.getR(),
                        varArea.checkHit(response.getX(), response.getY(), r),
                        response.getCreationTime()
                    );
                })
                .collect(Collectors.toList());
    }

    public void deleteHit(Long id, User user) {
        int deleted = hitResultRepository.deleteByIdAndUser(id, user);
        if (deleted == 0) {
            throw new IllegalArgumentException("Hit result not found or does not belong to user");
        }
    }

    public void deleteAllHits(User user) {
        hitResultRepository.deleteAllByUser(user);
    }


    private HitResultResponse toResponse(HitResult result) {
        HitResultResponse response = new HitResultResponse();
        response.setId(result.getId());
        response.setX(result.getX());
        response.setY(result.getY());
        response.setR(result.getR());
        response.setHit(result.isHit());
        response.setCreationTime(result.getCreationTime());
        return response;
    }
}
