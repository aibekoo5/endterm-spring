package com.aibek.preparingEndterm.service;

import com.aibek.preparingEndterm.dto.NationDto;

import java.util.List;

public interface NationService {
    List<NationDto> getAll();
    NationDto getById(Long id);
    NationDto createNation(NationDto nationDto);
    NationDto updateNation(Long id, NationDto nationDto);
    boolean delete(Long id);
}
