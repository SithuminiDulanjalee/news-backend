package lk.ijse.news.service;

import lk.ijse.news.model.News;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class NewsService {

    private final Map<Long, News> store = new LinkedHashMap<>();
    private long nextId = 1;

    public synchronized List<News> findAll() {
        return new ArrayList<>(store.values());
    }

    public synchronized Optional<News> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public synchronized News create(News news) {
        news.setId(nextId++);
        store.put(news.getId(), news);
        return news;
    }

    public synchronized Optional<News> update(Long id, News updated) {
        News existing = store.get(id);
        if (existing == null) {
            return Optional.empty();
        }
        existing.setTitle(updated.getTitle());
        existing.setContent(updated.getContent());
        existing.setAuthor(updated.getAuthor());
        return Optional.of(existing);
    }

    public synchronized boolean delete(Long id) {
        return store.remove(id) != null;
    }
}