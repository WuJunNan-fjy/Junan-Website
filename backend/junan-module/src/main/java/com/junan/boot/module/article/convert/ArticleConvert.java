package com.junan.boot.module.article.convert;

import com.junan.boot.module.article.controller.admin.vo.ArticleRespVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleSaveReqVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleCommentSubmitReqVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleDetailRespVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleRespVO;
import com.junan.boot.module.article.dal.dataobject.ArticleCommentDO;
import com.junan.boot.module.article.dal.dataobject.ArticleDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface ArticleConvert {

    ArticleConvert INSTANCE = Mappers.getMapper(ArticleConvert.class);

    ArticleDO convert(ArticleSaveReqVO bean);

    ArticleRespVO convert(ArticleDO bean);

    List<AppArticleRespVO> convertAppList(List<ArticleDO> list);

    AppArticleRespVO convertApp(ArticleDO bean);

    AppArticleDetailRespVO convertDetail(ArticleDO bean);

    ArticleCommentDO convert(AppArticleCommentSubmitReqVO bean);

}
