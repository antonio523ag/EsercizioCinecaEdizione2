package dev.antoniogrillo.corsocinecaeddue;

import dev.antoniogrillo.corsocinecaeddue.dto.req.LoginRequestDTO;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import tools.jackson.databind.ObjectMapper;

public interface GeneralTest {

    String BASE_URL = "/all/utente/login";

    MockMvc getMockMvc();
    ObjectMapper mapper();

    default String tokenUtente() throws Exception{
        LoginRequestDTO request = new LoginRequestDTO();
        request.setUsername("admin@admin.it");
        request.setPassword("admin");
        return "Bearer "+getMockMvc().perform(MockMvcRequestBuilders.post(BASE_URL)
                .content(mapper().writeValueAsString(request)))
                .andReturn().getResponse().getHeader("Authorization");
    }

    default String tokenAdmin() throws Exception {
        LoginRequestDTO request = new LoginRequestDTO();
        request.setUsername("utente@utente.it");
        request.setPassword("utente");
        return "Bearer "+getMockMvc().perform(MockMvcRequestBuilders.post(BASE_URL)
                        .content(mapper().writeValueAsString(request)))
                .andReturn().getResponse().getHeader("Authorization");
    }
}
