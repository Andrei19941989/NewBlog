import controllers.MainController;
import org.example.entity.Post;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import repositories.PostRepository;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Optional;

import static org.mockito.Mockito.when;
@WebMvcTest(MainController.class)
public class PostTestClass{
    @MockitoBean//имитация репризитория(мы к тевсту небудем подключатсья к базе данных)имитация базы данных
    private PostRepository postRepository;

    @Autowired//автоматическая инициализация
    private MockMvc mockMvc;//erunda

    @Test
    public void testGetPostById() throws Exception {
        Post p=new Post("ADV","politic",3);
        when(postRepository.findById(3)).thenReturn(Optional.of(p));//подмена реального запроса на имитацию
        mockMvc.perform(get("/posts/3")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(3)).andExpect(jsonPath("$.username").value("23fds"));//имитация запроса к серверу (сайт)
        verify(postRepository).findById(3);
    }


}