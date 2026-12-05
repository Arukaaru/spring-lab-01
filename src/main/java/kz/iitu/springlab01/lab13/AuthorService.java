package kz.iitu.springlab01.lab13;

import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@CacheConfig(cacheNames = "authors")
public class AuthorService {
    private final AuthorRepository repository;

    public AuthorService(AuthorRepository repository) { this.repository = repository; }

    @Transactional(readOnly = true)
    @Cacheable(key = "#p0", unless = "#result == null")
    public AuthorDto byId(long id) {
        return repository.findById(id).map(this::toDto).orElse(null);
    }

    @Transactional
    @CacheEvict(key = "#p0")
    public AuthorDto update(long id, String name, String bio) {
        AuthorEntity item = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Unknown author: " + id));
        item.setName(name);
        item.setBio(bio);
        return toDto(repository.saveAndFlush(item));
    }

    @Transactional
    @CacheEvict(key = "#p0")
    public void delete(long id) { repository.deleteById(id); }

    private AuthorDto toDto(AuthorEntity a) {
        return new AuthorDto(a.getId(), a.getName(), a.getBio());
    }
}
