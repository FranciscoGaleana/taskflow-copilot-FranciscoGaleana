package com.taskflow.integration;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Stream;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class ProjectSummaryIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getResumen_sinToken_devuelve401() throws Exception {
        mockMvc.perform(get("/projects/2/summary"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void getResumen_comoUsuarioNoPropietario_devuelve200() throws Exception {
        String token = tokenDe("ana", "ana123");

        mockMvc.perform(get("/projects/2/summary")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.projectId").value(2))
                .andExpect(jsonPath("$.projectName").value("App Móvil"));
    }

    @ParameterizedTest
    @MethodSource("resumenesDeSemilla")
    void getResumen_conSemilla_devuelveConteosEsperados(
            long projectId, String projectName, int totalTasks,
            int todo, int inProgress, int done, int overdue) throws Exception {
        String token = tokenDe("ana", "ana123");

        mockMvc.perform(get("/projects/" + projectId + "/summary")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.projectId").value(projectId))
                .andExpect(jsonPath("$.projectName").value(projectName))
                .andExpect(jsonPath("$.totalTasks").value(totalTasks))
                .andExpect(jsonPath("$.byStatus.TODO").value(todo))
                .andExpect(jsonPath("$.byStatus.IN_PROGRESS").value(inProgress))
                .andExpect(jsonPath("$.byStatus.DONE").value(done))
                .andExpect(jsonPath("$.overdue").value(overdue));
    }

    private static Stream<Arguments> resumenesDeSemilla() {
        return Stream.of(
                Arguments.of(1L, "Plataforma TaskFlow", 5, 3, 1, 1, 0),
                Arguments.of(2L, "App Móvil", 4, 1, 2, 1, 1),
                Arguments.of(3L, "Migración Legacy", 0, 0, 0, 0, 0));
    }

    private String tokenDe(String username, String password) throws Exception {
        String body = """
                { "username": "%s", "password": "%s" }
                """.formatted(username, password);
        String json = mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(json, "$.token");
    }
}
