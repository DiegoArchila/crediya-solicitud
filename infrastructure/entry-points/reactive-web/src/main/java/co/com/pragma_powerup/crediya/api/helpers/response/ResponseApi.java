package co.com.pragma_powerup.crediya.api.helpers.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResponseApi<T> {

    @JsonInclude(NON_NULL)
    private String typeException;

    @JsonInclude(NON_NULL)
    private String code;

    @JsonInclude(NON_NULL)
    private Boolean success;

    private String message;

    @JsonInclude(NON_NULL)
    private T data;

}
