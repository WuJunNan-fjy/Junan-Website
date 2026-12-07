package com.junan.boot.module.message.dal.mysql;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.message.controller.admin.vo.MessagePageReqVO;
import com.junan.boot.module.message.dal.dataobject.MessageDO;
import com.junan.boot.module.message.enums.MessageStatusEnum;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 留言 Mapper
 */
@Mapper
public interface MessageMapper extends BaseMapperX<MessageDO> {

    default PageResult<MessageDO> selectPage(MessagePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MessageDO>()
                .eqIfPresent(MessageDO::getType, reqVO.getType())
                .likeIfPresent(MessageDO::getNickname, reqVO.getNickname())
                .eqIfPresent(MessageDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(MessageDO::getCreateTime, reqVO.getBeginTime(), reqVO.getEndTime())
                .orderByDesc(MessageDO::getId));
    }

    /**
     * 查询公开可见的留言列表（已回复的留言才对外展示）
     *
     * @param type 留言类型，可为空
     * @return 留言列表
     */
    default List<MessageDO> selectPublicList(String type) {
        return selectList(new LambdaQueryWrapperX<MessageDO>()
                .eqIfPresent(MessageDO::getType, type)
                .eq(MessageDO::getStatus, MessageStatusEnum.REPLIED.getStatus()) // 仅展示已回复的留言
                .orderByDesc(MessageDO::getId));
    }

}
