package koteron.number_finder.service;

import koteron.number_finder.dto.NthNumberRequest;
import koteron.number_finder.exception.BadRequestException;
import koteron.number_finder.util.ExcelReader;
import koteron.number_finder.util.IntegerArrayUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NumberServiceImpl implements NumberService {
    private final ExcelReader excelReader;

    @Override
    public int findNthMin(NthNumberRequest nthNumberRequest) {
        if (nthNumberRequest.getN() < 1) {
            throw new BadRequestException("N is too low");
        }

        int[] integers = excelReader.readIntegers(nthNumberRequest.getFilePath());

        log.info("Read file: {}", nthNumberRequest.getFilePath());
        log.info("Found {} integers", integers.length);

        if (nthNumberRequest.getN() > integers.length) {
            throw new BadRequestException("N is greater than the array length");
        }

        return IntegerArrayUtils.quickSelectNthMin(integers, nthNumberRequest.getN());
    }
}
