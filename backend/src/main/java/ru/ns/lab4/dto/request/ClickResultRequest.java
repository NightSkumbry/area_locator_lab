package ru.ns.lab4.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import ru.ns.lab4.validation.r.ValidR;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClickResultRequest {

    @NotNull(message = "X should be set")
    private Double x;

    @NotNull(message = "Y should be set")
    private Double y;

    @NotNull(message = "R should be set")
    @ValidR
    private Double r;
}
