package com.example.add.features.wishlist.api;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class WishlistControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void postWishlists() throws Exception {
        mockMvc.perform(post("/api/wishlists")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"memberNo":1001,"productNo":"P0001"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.wishlistId").isNumber())
                .andExpect(jsonPath("$.memberNo").value(1001))
                .andExpect(jsonPath("$.productNo").value("P0001"))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    void deleteWishlists() throws Exception {
        mockMvc.perform(post("/api/wishlists")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"memberNo":1001,"productNo":"P0001"}
                                """))
                .andExpect(status().isOk());

        mockMvc.perform(delete("/api/wishlists")
                        .param("memberNo", "1001")
                        .param("productNo", "P0001"))
                .andExpect(status().isNoContent());
    }

    @Test
    void getWishlists() throws Exception {
        mockMvc.perform(post("/api/wishlists")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"memberNo":1001,"productNo":"P0001"}
                                """))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/wishlists").param("memberNo", "1001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].productNo").value("P0001"));
    }
}
