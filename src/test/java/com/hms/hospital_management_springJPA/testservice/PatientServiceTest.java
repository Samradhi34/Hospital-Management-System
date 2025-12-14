package com.hms.hospital_management_springJPA.testservice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hms.repository.PatientRepository;
import com.hms.service.PatientService;

/**
 * Alternative: If you use this, you can skip MockitoAnnotations.openMocks(this)
 * in @BeforeEach.
 */

@ExtendWith(MockitoExtension.class) // Enable Mokito -Integrates Mockito with JUnit 5
public class PatientServiceTest {

	// Creates a Dummy or fake object for a dependency
	@Mock
	private PatientRepository patientRepository;

	/**
	 *  Creates an instance of the class under test and injects mocks into it
	 *  
	 *  Here, patientRepository will be injected inside patientService
	 */
	@InjectMocks
	private PatientService patientService;

//	// Method annotated with @BeforeEach runs before every test.
//	@BeforeEach
//	void setup() {
//		MockitoAnnotations.openMocks(this);
//	}

	@Test
	void myFirstTest() {
		System.out.println("My first unit test in patient service tes");
	}
	


}
