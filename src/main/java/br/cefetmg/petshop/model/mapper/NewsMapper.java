package br.cefetmg.petshop.model.mapper;

import br.cefetmg.petshop.model.Journalist;
import br.cefetmg.petshop.model.News;
import br.cefetmg.petshop.model.dto.NewsDto;

public class NewsMapper {
    /*
    public static NewsDto toDto(News news){
        return NewsDto.builder()
                .id(news.getId())
                .journalists(
                        news.getJournalists()
                                .stream()
                                .map(Journalist::getId)
                                .toList()
                )
                .build();
    }

    public static News toEntity(NewsDto newsDto){
        News news = News.builder()
                .id(newsDto.getId())
                .build();
    }*/
}
