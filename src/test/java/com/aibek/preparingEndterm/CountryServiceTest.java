package com.aibek.preparingEndterm;

import com.aibek.preparingEndterm.dto.CountryDto;
import com.aibek.preparingEndterm.service.CountryService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class CountryServiceTest {
    @Autowired
    private CountryService countryService;

    @Test
    void getAllTest(){
        List<CountryDto> countryDtoList = countryService.getAll();

        Assertions.assertNotNull(countryDtoList);
        Assertions.assertNotEquals(0, countryDtoList.size());

        for (int i = 0; i < countryDtoList.size(); i++) {
            CountryDto countryDto = countryDtoList.get(i);

            Assertions.assertNotNull(countryDto);

            Assertions.assertNotNull(countryDto.getId());
            Assertions.assertNotNull(countryDto.getNameDto());
            Assertions.assertNotNull(countryDto.getContinent());
            Assertions.assertTrue(countryDto.getPopulationDto() > 0);
        }
    }

    @Test
    void getByIdTest(){
        Random random = new Random();
        int randomIndex = random.nextInt(countryService.getAll().size());
        Long someIndex = countryService.getAll().get(randomIndex).getId();

        CountryDto countryDto = countryService.getById(someIndex);

        Assertions.assertNotNull(countryDto);

        Assertions.assertNotNull(countryDto.getId());
        Assertions.assertNotNull(countryDto.getNameDto());
        Assertions.assertNotNull(countryDto.getContinent());
        Assertions.assertTrue(countryDto.getPopulationDto() > 0);
    }

    @Test
    void addTest(){
        CountryDto countryDto = new CountryDto();
        countryDto.setNameDto("French");
        countryDto.setContinent("Eu");

        CountryDto add = countryService.createCountry(countryDto);

        Assertions.assertNotNull(add);

        Assertions.assertNotNull(add.getId());
        Assertions.assertNotNull(add.getNameDto());
        Assertions.assertNotNull(add.getContinent());

        CountryDto added = countryService.getById(add.getId());

        Assertions.assertNotNull(added);

        Assertions.assertNotNull(added.getId());
        Assertions.assertNotNull(added.getNameDto());
        Assertions.assertNotNull(added.getContinent());

        Assertions.assertEquals(add.getId(), added.getId());
        Assertions.assertEquals(add.getNameDto(), added.getNameDto());
        Assertions.assertEquals(add.getContinent(), added.getContinent());
    }

    @Test
    void updateTest(){
        Random random = new Random();
        int randomIndex = random.nextInt(countryService.getAll().size());
        Long someIndex = countryService.getAll().get(randomIndex).getId();

        CountryDto newCountry = CountryDto
                .builder()
                .id(someIndex)
                .nameDto("kazakh")
                .continent("eu")
                .build();

        CountryDto update = countryService.updateCountry(newCountry.getId(), newCountry);

        Assertions.assertNotNull(update);

        Assertions.assertNotNull(update.getId());
        Assertions.assertNotNull(update.getNameDto());
        Assertions.assertNotNull(update.getContinent());

        Assertions.assertEquals(newCountry.getId(), update.getId());
        Assertions.assertEquals(newCountry.getNameDto(), update.getNameDto());
        Assertions.assertEquals(newCountry.getContinent(), update.getContinent());

        CountryDto updated = countryService.getById(someIndex);

        Assertions.assertNotNull(updated);

        Assertions.assertNotNull(updated.getId());
        Assertions.assertNotNull(updated.getNameDto());
        Assertions.assertNotNull(updated.getContinent());

        Assertions.assertEquals(updated.getId(), update.getId());
        Assertions.assertEquals(updated.getNameDto(), update.getNameDto());
        Assertions.assertEquals(updated.getContinent(), update.getContinent());
    }

    @Test
    void deleteTest(){
        Random random = new Random();
        int randomIndex = random.nextInt(countryService.getAll().size());
        Long someIndex = countryService.getAll().get(randomIndex).getId();

        Assertions.assertTrue(countryService.delete(someIndex));

        CountryDto deleted = countryService.getById(someIndex);

        Assertions.assertNull(deleted);
    }
}
