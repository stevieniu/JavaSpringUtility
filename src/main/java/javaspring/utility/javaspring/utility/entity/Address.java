package javaspring.utility.javaspring.utility.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Address {
    private String line;
    private String city;
    private String state;
    @JsonProperty("postal_code")
    private String postCode;
    private String country;
}
