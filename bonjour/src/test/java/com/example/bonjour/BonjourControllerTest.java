package com.example.bonjour;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(BonjourController.class)
class BonjourControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void pageAfficheBonjour() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString(">Bonjour</h1>")));
    }

    @Test
    void pageUtiliseLeTemplateBonjourAvecLeMessage() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("bonjour"))
                .andExpect(model().attribute("message", "Bonjour"))
                .andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_HTML))
                .andExpect(content().string(containsString("<title>Bonjour</title>")));
    }

    @Test
    void pageDitBonjourAuVisiteurQuandLePrenomEstDansLAdresse() throws Exception {
        mockMvc.perform(get("/").param("prenom", "Marie"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("prenom", "Marie"))
                .andExpect(content().string(containsString("<h1>Bonjour Marie</h1>")));
    }
}
