package cristiancicale.G2S2U5.services;

import cristiancicale.G2S2U5.entities.BlogPost;
import cristiancicale.G2S2U5.exceptions.NotFoundException;
import cristiancicale.G2S2U5.payloads.NewBlogPostPayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class BlogPostService {
    private List<BlogPost> blogPostDB = new ArrayList<>();

    public List<BlogPost> findAll() {
        return this.blogPostDB;
    }

    public BlogPost findById(long blogPostId) {
        BlogPost found = null;

        for (BlogPost blogPost : blogPostDB) {
            if (blogPost.getId() == blogPostId) found = blogPost;
        }
        if (found == null) throw new NotFoundException(blogPostId);
        return found;
    }

    public BlogPost saveBlogPost(NewBlogPostPayload body) {
        BlogPost newBlogPost = new BlogPost(body.getCategoria(), body.getTitolo(), body.getContenuto(), body.getTempoDiLettura());
        this.blogPostDB.add(newBlogPost);
        log.info("Il blogPost " + newBlogPost.getId() + " è stato creato correttamente!");
        return newBlogPost;
    }

    public BlogPost findByIdAndUpdate(long blogPostId, NewBlogPostPayload body) {
        BlogPost found = null;

        for (BlogPost blogPost : blogPostDB) {
            if (blogPost.getId() == blogPostId) {
                found = blogPost;
                found.setCategoria(body.getCategoria());
                found.setTitolo(body.getTitolo());
                found.setContenuto(body.getContenuto());
                found.setTempoDiLettura(body.getTempoDiLettura());
            }
        }
        if (found == null) throw new NotFoundException(blogPostId);
        return found;
    }

    public void findByIdAndDelete(long blogPostId) {
        BlogPost found = null;

        for (BlogPost blogPost : blogPostDB) {
            if (blogPost.getId() == blogPostId) found = blogPost;
        }
        if (found == null) throw new NotFoundException(blogPostId);
        this.blogPostDB.remove(found);
    }
}
