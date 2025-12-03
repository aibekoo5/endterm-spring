package com.aibek.preparingEndterm;

import com.aibek.preparingEndterm.dto.CityDto;
import com.aibek.preparingEndterm.service.CityService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class CityServiceTest {
    @Autowired
    private CityService cityService;

    @Test
    void getAllTest(){
        List<CityDto> cityDtos = cityService.getAll();

        Assertions.assertNotNull(cityDtos);
        Assertions.assertNotEquals(0, cityDtos.size());

        for (CityDto cityDto : cityDtos) {
            Assertions.assertNotNull(cityDto.getId());
            Assertions.assertNotNull(cityDto.getNameDto());
            Assertions.assertNotNull(cityDto.getPopulationDto());
            Assertions.assertNotNull(cityDto.getCountryId());
        }
    }

    @Test
    void getByIdTest(){
        Random random = new Random();
        int index = random.nextInt(cityService.getAll().size());
        Long cityId = cityService.getAll().get(index).getId();

        CityDto cityDto = cityService.getById(cityId);

        Assertions.assertNotNull(cityDto);
        Assertions.assertNotNull(cityDto.getId());
        Assertions.assertNotNull(cityDto.getNameDto());
        Assertions.assertNotNull(cityDto.getPopulationDto());
        Assertions.assertNotNull(cityDto.getCountryId());
    }

    @Test
    void createCityTest(){
        CityDto newCity = CityDto.builder()
                .nameDto("NewCity")
                .populationDto(123456)
                .countryId(1L)
                .build();

        CityDto created = cityService.createCity(newCity);

        Assertions.assertNotNull(created);
        Assertions.assertNotNull(created.getId());
        Assertions.assertEquals(newCity.getNameDto(), created.getNameDto());
        Assertions.assertEquals(newCity.getPopulationDto(), created.getPopulationDto());
        Assertions.assertEquals(newCity.getCountryId(), created.getCountryId());

        CityDto loaded = cityService.getById(created.getId());

        Assertions.assertEquals(created.getId(), loaded.getId());
        Assertions.assertEquals(created.getNameDto(), loaded.getNameDto());
        Assertions.assertEquals(created.getPopulationDto(), loaded.getPopulationDto());
        Assertions.assertEquals(created.getCountryId(), loaded.getCountryId());
    }

    @Test
    void deleteCityTest(){
        Random random = new Random();
        int index = random.nextInt(cityService.getAll().size());
        Long cityId = cityService.getAll().get(index).getId();

        Assertions.assertTrue(cityService.delete(cityId));

        CityDto deleted = cityService.getById(cityId);
        Assertions.assertNull(deleted);
    }
}
