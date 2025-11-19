package koteron.number_finder.service;

import koteron.number_finder.dto.NthNumberRequest;

public interface NumberService {
    int findNthMin(NthNumberRequest nthNumberRequest);
}
