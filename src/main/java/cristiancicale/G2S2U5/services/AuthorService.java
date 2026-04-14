package cristiancicale.G2S2U5.services;

import cristiancicale.G2S2U5.entities.Author;
import cristiancicale.G2S2U5.exceptions.NotFoundException;
import cristiancicale.G2S2U5.payloads.NewAuthorPayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class AuthorService {
    private List<Author> authorsDB = new ArrayList<>();

    public List<Author> findAll() {
        return this.authorsDB;
    }

    public Author findById(long authorId) {
        Author found = null;

        for (Author author : authorsDB) {
            if (author.getId() == authorId) found = author;
        }
        if (found == null) throw new NotFoundException(authorId);
        return found;
    }

    public Author saveAuthor(NewAuthorPayload body) {
        Author newAuthor = new Author(body.getNome(), body.getCognome(), body.getEmail(), body.getDataDiNascita());
        this.authorsDB.add(newAuthor);
        log.info("L'autore " + newAuthor.getId() + " è stato creato correttamente!");
        return newAuthor;
    }

    public Author findByIdAndUpdate(long authorId, NewAuthorPayload body) {
        Author found = null;

        for (Author author : authorsDB) {
            if (author.getId() == authorId) {
                found = author;
                found.setNome(body.getNome());
                found.setCognome(body.getCognome());
                found.setEmail(body.getEmail());
                found.setDataDiNascita(body.getDataDiNascita());
            }
        }
        if (found == null) throw new NotFoundException(authorId);
        return found;
    }

    public void findByIdAndDelete(long authorId) {
        Author found = null;

        for (Author author : authorsDB) {
            if (author.getId() == authorId) found = author;
        }
        if (found == null) throw new NotFoundException(authorId);
        this.authorsDB.remove(found);
    }
}
