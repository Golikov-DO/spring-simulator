package com.javarush.springsimulator.model.user;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponseTo {
    Long id;
    String login;
    String password;

    @JsonProperty("firstname")
    String firstName;

    @JsonProperty("lastname")
    String lastName;
}
