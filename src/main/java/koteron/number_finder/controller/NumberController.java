package koteron.number_finder.controller;

import io.swagger.v3.oas.annotations.Operation;
import koteron.number_finder.dto.NthNumberRequest;
import koteron.number_finder.service.NumberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/number")
@RequiredArgsConstructor
@Slf4j
public class NumberController {

    private final NumberService numberService;

    @Operation(
            summary = "Get Nth smallest number from Excel",
            description = "Returns Nth smallest number through running " +
                    "quickselect on numbers from the given Excel file"
    )
    @PostMapping("/smallest")
    public int findNthSmallest(@RequestBody NthNumberRequest nthNumberRequest) {
        int foundInteger = numberService.findNthMin(nthNumberRequest);
        log.info("Found the {} smallest number: {}", nthNumberRequest.getN(), foundInteger);
        return foundInteger;
    }
}
