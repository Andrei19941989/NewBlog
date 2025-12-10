package controllers;



import jakarta.transaction.Transactional;
import org.example.entity.Comment;
import org.example.entity.Post;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import repositories.CommentRepository;
import repositories.PostRepository;


//@RestController//анатация с помощью корлер спринг понимает что это класс конролер
@Controller//анотация для html страницы
public class MainController {
    @Autowired//автомтаическое  присванивание переменной
    private CommentRepository commentRepository;
    @Autowired
    private PostRepository postRepository;
    @GetMapping("/")//обрабатывает  запросы к серверу
    public String mainPage()
    {
        return "MainPage";
    }
    @PostMapping("/posts/add")//метод ьдля добавления нового пользователя
    @Transactional
//анотацяи которая офрмирует действия с базой данных в рамках однйо тразакцией(одлна транзация эт о один список действий)
    public String addPost(@RequestParam String title,@RequestParam String description)
    {
        Post p=new Post(title,description);
        postRepository.save(p);//сохранение в базу данных ноовго пользователя
        return "redirect:/";//перенаправление на другую страницу
    }
    @GetMapping("/posts/formpost")
    public String formPost(Model model)
    {
        model.addAttribute("post",new Post());
        return "AddPost";
    }
    @PostMapping("/comments/add")
    @Transactional
    public String addComment(@RequestParam String author,@RequestParam String text,@RequestParam int post_id) {
        Comment c = new Comment(author, text, post_id);
        commentRepository.save(c);
        return  "redirect:/";
    }

    @ResponseBody
    @GetMapping("/posts/{id}")
    public Post getPostById(@PathVariable int id)//PathVariable-нтоация значение переменной из самого пути(GetMapping)
    {
        return postRepository.findById(id).get();

    }


}