package com.examly.springapp;

import java.io.File;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

@SpringBootTest(classes = SpringappApplication.class)
@AutoConfigureMockMvc
class SpringappApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testAddDonor() throws Exception {
        String donorJson = "{\"name\":\"John Doe\",\"bloodGroup\":\"O+\",\"age\":28,\"contactNumber\":\"9876543210\"}";
        mockMvc.perform(MockMvcRequestBuilders.post("/addDonor")
                .contentType(MediaType.APPLICATION_JSON)
                .content(donorJson)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAllDonors() throws Exception {
        mockMvc.perform(get("/getAllDonors")
                .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    // Directory & File Structure Tests

    @Test
    public void test_Controller_Directory_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/controller").isDirectory());
    }

    @Test
    public void test_Model_Directory_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/model").isDirectory());
    }

    @Test
    public void test_Service_Directory_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/service").isDirectory());
    }

    @Test
    public void test_Repository_Directory_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/repository").isDirectory());
    }

    @Test
    public void test_Configuration_Directory_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/configuration").isDirectory());
    }

    @Test
    public void test_ApiController_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/controller/ApiController.java").isFile());
    }

    @Test
    public void test_Donor_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/model/Donor.java").isFile());
    }

    // Class Existence Tests

    @Test
    public void test_ApiController_Class_Exists() {
        checkClassExists("com.examly.springapp.controller.ApiController");
    }

    @Test
    public void test_DonorService_Class_Exists() {
        checkClassExists("com.examly.springapp.service.DonorService");
    }

    @Test
    public void test_DonorRepo_Class_Exists() {
        checkClassExists("com.examly.springapp.repository.DonorRepository");
    }

    @Test
    public void test_DonorModel_Class_Exists() {
        checkClassExists("com.examly.springapp.model.Donor");
    }

    // Field Validations

    @Test
    public void test_Donor_Model_Has_name_Field() {
        checkFieldExists("com.examly.springapp.model.Donor", "name");
    }

    @Test
    public void test_Donor_Model_Has_bloodGroup_Field() {
        checkFieldExists("com.examly.springapp.model.Donor", "bloodGroup");
    }

    @Test
    public void test_Donor_Model_Has_age_Field() {
        checkFieldExists("com.examly.springapp.model.Donor", "age");
    }

    @Test
    public void test_Donor_Model_Has_contactNumber_Field() {
        checkFieldExists("com.examly.springapp.model.Donor", "contactNumber");
    }

    @Test
    public void test_DonorRepository_Extends_JpaRepository() {
        checkClassImplementsInterface("com.examly.springapp.repository.DonorRepository", "org.springframework.data.jpa.repository.JpaRepository");
    }

    @Test
    public void test_CorsConfiguration_Class_Exists() {
        checkClassExists("com.examly.springapp.configuration.CorsConfig");
    }

    @Test
    public void test_CorsConfiguration_Has_Configuration_Annotation() {
        checkClassHasAnnotation("com.examly.springapp.configuration.CorsConfig", "org.springframework.context.annotation.Configuration");
    }

    // ---------- Reusable Helper Methods ----------

    private void checkClassExists(String className) {
        try {
            Class.forName(className);
        } catch (ClassNotFoundException e) {
            fail("Class " + className + " does not exist.");
        }
    }

    private void checkFieldExists(String className, String fieldName) {
        try {
            Class<?> clazz = Class.forName(className);
            clazz.getDeclaredField(fieldName);
        } catch (ClassNotFoundException | NoSuchFieldException e) {
            fail("Field " + fieldName + " in class " + className + " does not exist.");
        }
    }

    private void checkClassImplementsInterface(String className, String interfaceName) {
        try {
            Class<?> clazz = Class.forName(className);
            Class<?> interfaceClazz = Class.forName(interfaceName);
            assertTrue(interfaceClazz.isAssignableFrom(clazz));
        } catch (ClassNotFoundException e) {
            fail("Class or interface does not exist: " + className + ", " + interfaceName);
        }
    }

    private void checkClassHasAnnotation(String className, String annotationName) {
        try {
            Class<?> clazz = Class.forName(className);
            Class<?> annotationClazz = Class.forName(annotationName);
            assertTrue(clazz.isAnnotationPresent((Class<? extends java.lang.annotation.Annotation>) annotationClazz));
        } catch (ClassNotFoundException e) {
            fail("Class or annotation does not exist: " + className + ", " + annotationName);
        }
    }
}
