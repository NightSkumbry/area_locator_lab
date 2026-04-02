package ru.ns.lab4.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthStatusResponse {
    private boolean authenticated;
    private String username;
}
