package com.example.records;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.nullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AppRecordApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AppRecordRepository repository;

    @BeforeEach
    void startWithEmptyStorage() {
        repository.deleteAll();
    }

    @Test
    void createRecordReturns201WithActiveStatus() throws Exception {
        mockMvc.perform(post("/api/records")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Water the plants\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.title").value("Water the plants"))
                .andExpect(jsonPath("$.status").value("ACTIVE"))
                .andExpect(jsonPath("$.completedAt").value(nullValue()));
    }

    @Test
    void createRecordWithBlankTitleReturns400() throws Exception {
        mockMvc.perform(post("/api/records")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"  \"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("VALIDATION_ERROR"));
    }

    @Test
    void readRecordReturnsTheCreatedRecord() throws Exception {
        String id = createRecord("Read me back");

        mockMvc.perform(get("/api/records/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.title").value("Read me back"))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    void readUnknownRecordReturns404WithErrorBody() throws Exception {
        mockMvc.perform(get("/api/records/does-not-exist"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("NOT_FOUND"))
                .andExpect(jsonPath("$.message").isNotEmpty());
    }

    @Test
    void listRecordsReturnsTheCreatedRecords() throws Exception {
        String id = createRecord("Listed record");

        mockMvc.perform(get("/api/records"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].id", hasItem(id)));
    }

    @Test
    void completeActiveRecordStoresStatusDoneAndCompletedAt() throws Exception {
        String id = createRecord("Finish the report");

        mockMvc.perform(put("/api/records/" + id + "/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"status\":\"DONE\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("DONE"));

        AppRecord stored = repository.findById(id).orElseThrow();
        assertThat(stored.getStatus()).isEqualTo(AppRecordStatus.DONE);
        assertThat(stored.getCompletedAt()).isNotNull();
    }

    @Test
    void changeStatusWithInvalidValueReturns400() throws Exception {
        String id = createRecord("Try a wrong status");

        mockMvc.perform(put("/api/records/" + id + "/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"status\":\"ARCHIVED\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("INVALID_STATUS"));
    }

    @Test
    void reactivateDoneRecordReturns409() throws Exception {
        String id = createRecord("Reopen attempt");
        mockMvc.perform(put("/api/records/" + id + "/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"status\":\"DONE\"}"));

        mockMvc.perform(put("/api/records/" + id + "/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"status\":\"ACTIVE\"}"))
                .andExpect(status().isConflict());
    }

    private String createRecord(String title) throws Exception {
        String body = mockMvc.perform(post("/api/records")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"" + title + "\"}"))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(body, "$.id");
    }
}
