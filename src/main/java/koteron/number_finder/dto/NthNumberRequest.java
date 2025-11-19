package koteron.number_finder.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class NthNumberRequest {
    @Schema(description = "Number of the min number")
    private int n;

    @Schema(description = "Path to excel file with numbers")
    @JsonProperty(value = "file_path")
    private String filePath;
}
