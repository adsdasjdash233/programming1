package hspark.springdeveloper.dto;

import hspark.springdeveloper.dao.Article;

public class ArticleViewResponse {
    private Long id;
    private String title;
    private String content;

    public ArticleViewResponse() {
    }

    public ArticleViewResponse(Long id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
    }

    public ArticleViewResponse(Article article) {
    }

    public Long getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getContent() {
        return content;
    }
}