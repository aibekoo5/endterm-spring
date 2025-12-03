package com.aibek.preparingEndterm.service;

import com.aibek.preparingEndterm.dto.CountryDto;

import java.util.List;

public interface CountryService {
    List<CountryDto> getAll();
    CountryDto getById(Long id);
    CountryDto createCountry(CountryDto countryDto);
    CountryDto updateCountry(Long id, CountryDto countryDto);
    boolean delete(Long id);
}
