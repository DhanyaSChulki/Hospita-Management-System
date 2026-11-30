package com.example.medinova;

import com.example.medinova.dto.PatientDTO;
import com.example.medinova.exception.ResourceNotFoundException;
import com.example.medinova.repository.PatientRepository;
import com.example.medinova.service.PatientServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;

class PatientServiceImplTest {

    private final PatientRepository repository = Mockito.mock(PatientRepository.class);
    private final PatientServiceImpl service = new PatientServiceImpl(repository);

    private PatientDTO validDto() {
        PatientDTO dto = new PatientDTO();
        dto.setPatientName("Test Patient");
        dto.setAge(30);
        dto.setGender("Male");
        dto.setAdmissionDate(LocalDate.now());
        dto.setAilment("Fever");
        dto.setAssignedDoctor("Dr. Smith");
        return dto;
    }

    @Test
    void getByIdThrowsWhenMissing() {
        Mockito.when(repository.findById(99)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.getPatientById(99));
    }

    @Test
    void invalidAgeIsRejected() {
        PatientDTO dto = validDto();
        dto.setAge(150);
        assertThrows(IllegalArgumentException.class, () -> service.addPatient(dto));
    }

    @Test
    void invalidGenderIsRejected() {
        PatientDTO dto = validDto();
        dto.setGender("Robot");
        assertThrows(IllegalArgumentException.class, () -> service.addPatient(dto));
    }

    @Test
    void invalidDateRangeIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> service.getPatientsByAdmissionDateRange(LocalDate.now(), LocalDate.now().minusDays(5)));
    }
}
