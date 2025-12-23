package dev.antoniogrillo.corsocinecaeddue.allergenecontroller;

import dev.antoniogrillo.corsocinecaeddue.CorsoCinecaEdDueApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@AutoConfigureMockMvc(addFilters = false)
@SpringBootTest
@ContextConfiguration(classes = CorsoCinecaEdDueApplication.class)
public class FindTest {

    @Autowired
    private MockMvc mock;

    @Test
    public void testFindByIdConIdEsistente() throws Exception {
        String s=("/authorized/allerene/find/id/{id}");
        mock.perform(MockMvcRequestBuilders.get(s,13))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(MockMvcResultMatchers.jsonPath("$.nome").exists())
                .andExpect(MockMvcResultMatchers.jsonPath("$.nome").value("Lupino e derivati"))
                .andReturn();
    }

    @Test
    public void testFindByIdConIdNonEsistente() throws Exception{
        String s=("/authorized/allerene/find/id/{id}");
        mock.perform(MockMvcRequestBuilders.get(s,1300))
                .andExpect(MockMvcResultMatchers.status().isNotFound())
                .andReturn();
    }

    @Test
    public void testFindAll() throws Exception {
        String s=("/authorized/allergene/find/all");
        mock.perform(MockMvcRequestBuilders.get(s))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(MockMvcResultMatchers.jsonPath("$.nome").exists())
                .andExpect(MockMvcResultMatchers.jsonPath("$.nome").value("Lupino e derivati"))
                .andReturn();
    }

    public void testFindByNomeConNomeEsistente(){
        String s=("/authorized/allergene/find/nome");
    }


    public void testFindByNomeConNomeNonEsistente(){
        String s=("/authorized/allergene/find/nome");
    }





}
