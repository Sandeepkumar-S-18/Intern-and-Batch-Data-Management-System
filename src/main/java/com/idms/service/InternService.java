package com.idms.service;

import com.idms.dto.InternDTO;
import java.util.List;

public interface InternService {
    InternDTO addIntern(InternDTO internDTO);
    InternDTO updateIntern(Long id, InternDTO internDTO);
    void deleteIntern(Long id);
    InternDTO getInternById(Long id);
    List<InternDTO> getAllInterns();
    List<InternDTO> searchInterns(String name, String idCardType);
}
