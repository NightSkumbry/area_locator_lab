package ru.ns.lab4.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import ru.ns.lab4.validation.r.ValidR;
import ru.ns.lab4.validation.x.ValidX;
import ru.ns.lab4.validation.y.ValidY;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HitResultRequest {

    @NotNull(message = "X should be set")
    @ValidX
    private Double x;

    @NotNull(message = "Y should be set")
    @ValidY
    private Double y;

    @NotNull(message = "R should be set")
    @ValidR
    private Double r;
}
