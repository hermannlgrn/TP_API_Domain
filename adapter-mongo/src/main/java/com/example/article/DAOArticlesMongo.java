package com.example.article;

import com.example.domain.IDAOArticle;
import com.example.domain.Article;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class DAOArticlesMongo implements IDAOArticle {
    @Autowired
    ArticleMongoRepository mongoRepository;

//region Avoir tous les articles
    @Override
    public List<Article> getAll() {
        List<ArticleMongo> mongoArticleList = mongoRepository.findAll();
        return mongoArticleList.stream()
                .map(mongoArticle -> {
                    Article domainArticle = new Article();
                    domainArticle.id = mongoArticle.id;
                    domainArticle.title = mongoArticle.title;
                    domainArticle.description = mongoArticle.description;
                    return domainArticle;
                })
                .collect(Collectors.toList());
    }
//endregion

//region Trouver un article via son ID
    @Override
    public Optional<Article> findById(String id) {
        return mongoRepository.findById(id)
            .map(mongoArticle -> {
                Article domainArticle = new Article();
                domainArticle.id = mongoArticle.id;
                domainArticle.title = mongoArticle.title;
                domainArticle.description = mongoArticle.description;
                return domainArticle;
            });
    }
//endregion

//region Pour sauvegarder, modifier ou créer un article
    @Override
    public boolean existsByTitle(String title) {
        return mongoRepository.existsByTitle(title);
}

    @Override
    public boolean existsByTitleAndIdNot(String title, String id) {
        return mongoRepository.existsByTitleAndIdNot(title, id);
    }

    @Override
    public Article save(Article domainArticle) {
        ArticleMongo mongoArticle = new ArticleMongo();
        mongoArticle.id = domainArticle.id;
        mongoArticle.title = domainArticle.title;
        mongoArticle.description = domainArticle.description;

        ArticleMongo savedMongoArticle = mongoRepository.save(mongoArticle);

        Article savedDomainArticle = new Article();
        savedDomainArticle.id = savedMongoArticle.id;
        savedDomainArticle.title = savedMongoArticle.title;
        savedDomainArticle.description = savedMongoArticle.description;

        return savedDomainArticle;
    }
//endregion

//region Pour supprimer un article
    @Override
    public boolean deleteById(String id) {
        if (mongoRepository.existsById(id)) {
            mongoRepository.deleteById(id);
            return true;
        }
        return false;
    }

//endregion
}
