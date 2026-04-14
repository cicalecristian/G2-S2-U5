package cristiancicale.G2S2U5.controllers;

import cristiancicale.G2S2U5.entities.BlogPost;
import cristiancicale.G2S2U5.payloads.NewBlogPostPayload;
import cristiancicale.G2S2U5.services.BlogPostService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blogPosts")
public class BlogPostController {
    private final BlogPostService blogPostService;

    public BlogPostController(BlogPostService blogPostService) {
        this.blogPostService = blogPostService;
    }

    @GetMapping
    public List<BlogPost> findAll() {
        return this.blogPostService.findAll();
    }

    @GetMapping("/{blogPostId}")
    public BlogPost getBlogPostById(@PathVariable long blogPostId) {
        return this.blogPostService.findById(blogPostId);
    }

    @ResponseStatus(HttpStatus.CREATED) // 201
    @PostMapping
    public BlogPost createBlogPost(@RequestBody NewBlogPostPayload body) {
        return this.blogPostService.saveBlogPost(body);
    }

    @PutMapping("/{blogPostId}")
    public BlogPost getBlogPostByIdAndUpdate(@PathVariable long blogPostID, @RequestBody NewBlogPostPayload body) {
        return this.blogPostService.findByIdAndUpdate(blogPostID, body);
    }

    @DeleteMapping("/{blogPostId}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // 204
    public void getBlogPostByIdAndDelete(@PathVariable long blogPostId) {
        this.blogPostService.findByIdAndDelete(blogPostId);
    }
}