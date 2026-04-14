package cristiancicale.G2S2U5.controllers;

import cristiancicale.G2S2U5.entities.Author;
import cristiancicale.G2S2U5.payloads.NewAuthorPayload;
import cristiancicale.G2S2U5.services.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {
    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public List<Author> findAll() {
        return this.authorService.findAll();
    }

    @GetMapping("/{authorId}")
    public Author getAuthorById(@PathVariable long authorId) {
        return this.authorService.findById(authorId);
    }

    @ResponseStatus(HttpStatus.CREATED) // 201
    @PostMapping
    public Author createAuthor(@RequestBody NewAuthorPayload body) {
        return this.authorService.saveAuthor(body);
    }

    @PutMapping("/{authorId}")
    public Author getAuthorByIdAndUpdate(@PathVariable long authorID, @RequestBody NewAuthorPayload body) {
        return this.authorService.findByIdAndUpdate(authorID, body);
    }

    @DeleteMapping("/{authorId}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // 204
    public void getAuthorByIdAndDelete(@PathVariable long authorId) {
        this.authorService.findByIdAndDelete(authorId);
    }
}