package com.example.article;

import com.example.domain.Article;
import com.example.domain.IDAOArticle;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class DAOArticleSQL implements IDAOArticle {

    private final ArticleSQLRepository sqlRepository;
//region Avoir tout les articles
    public DAOArticleSQL(ArticleSQLRepository sqlRepository) {
        this.sqlRepository = sqlRepository;
    }
    @Override
    public List<Article> getAll() {
        List<ArticleSQL> sqlArticleList = sqlRepository.findAll();
        return sqlArticleList.stream()
                .map(sqlArticle -> {
                    Article domainArticle = new Article();
                    domainArticle.id = String.valueOf(sqlArticle.getId());
                    domainArticle.title = sqlArticle.getTitle();
                    domainArticle.description = sqlArticle.getDescription();
                    return domainArticle;
                })
                .collect(Collectors.toList());
    }
//endregion

//region Avoir un article selon son ID
    @Override
    public Optional<Article> findById(String id) {
        return sqlRepository.findById(Long.parseLong(id))
                .map(this::toArticle);
    }
//endregion

//region Pour la modification ou création d'un article
    @Override
    public boolean existsByTitle(String title) {
        return sqlRepository.existsByTitle(title);
    }

    @Override
    public boolean existsByTitleAndIdNot(String title, String id) {
        return sqlRepository.existsByTitleAndIdNot(title, Long.parseLong(id));
    }

    @Override
    public Article save(Article domainArticle) {
        ArticleSQL sqlArticle = toArticleSQL(domainArticle);
        ArticleSQL savedSqlArticle = sqlRepository.save(sqlArticle);
        return toArticle(savedSqlArticle);
    }
//endregion

//region Supprimer un Article
    @Override
    public boolean deleteById(String id) {
        if (sqlRepository.existsById(Long.parseLong(id))) {
            sqlRepository.deleteById(Long.parseLong(id));
            return true;
        }
        return false;
    }
//endregion

//region Conversion SQL
    // Méthodes de conversion
    private Article toArticle(ArticleSQL sqlArticle) {
        Article domainArticle = new Article();
        domainArticle.id = String.valueOf(sqlArticle.getId());
        domainArticle.title = sqlArticle.getTitle();
        domainArticle.description = sqlArticle.getDescription();
        return domainArticle;
    }

    private ArticleSQL toArticleSQL(Article domainArticle) {
        ArticleSQL sqlArticle = new ArticleSQL();
        if (domainArticle.id != null && !domainArticle.id.isEmpty()) {
            sqlArticle.setId(Long.parseLong(domainArticle.id));
        }
        sqlArticle.setTitle(domainArticle.title);
        sqlArticle.setDescription(domainArticle.description);
        return sqlArticle;
    }
//endregion
}