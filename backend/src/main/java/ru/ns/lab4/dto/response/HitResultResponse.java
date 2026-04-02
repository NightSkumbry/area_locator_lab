package ru.ns.lab4.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HitResultResponse {

    private Long id;
    private Double x;
    private Double y;
    private Integer r;
    private Boolean hit;
    private java.time.Instant creationTime;
}
