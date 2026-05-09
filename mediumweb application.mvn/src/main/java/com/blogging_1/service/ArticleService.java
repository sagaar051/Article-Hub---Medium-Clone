package com.blogging_1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blogging_1.model.ArticleModel;
import com.blogging_1.model.UserModel;
import com.blogging_1.model.Visibility;
import com.blogging_1.repository.ArticleRepository;
@Service
public class ArticleService {

    @Autowired
    private ArticleRepository articleRepository;

    public ArticleModel createArticle(String title, String content, Visibility visibility, UserModel author) {
        ArticleModel article = new ArticleModel();
        article.setTitle(title);
        article.setContent(content);
        article.setVisibility(visibility);
        article.setAuthor(author);
        return articleRepository.save(article);
    }

    public List<ArticleModel> getVisibleArticles(UserModel user) {
        return articleRepository.findByVisibilityOrAuthor(Visibility.PUBLIC, user);
    }

    public List<ArticleModel> getMyArticles(UserModel author) {
        return articleRepository.findByAuthor(author);
    }

    
    public String deleteArticle(Long id) {
        if (!articleRepository.existsById(id)) {
            return "User with ID " + id + " does not exist.";
        }

        articleRepository.deleteById(id);
        return "User with ID " + id + " deleted successfully.";
    }

}
