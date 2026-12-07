package com.junan.boot.module.message.convert;

import com.junan.boot.module.message.controller.admin.vo.*;
import com.junan.boot.module.message.dal.dataobject.MessageDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface MessageConvert {

    MessageConvert INSTANCE = Mappers.getMapper(MessageConvert.class);

    MessageRespVO convert(MessageDO bean);

    List<MessageRespVO> convertList(List<MessageDO> list);

    MessageDO convert(MessageSubmitReqVO bean);

    MessageDO convert(MessageReplyReqVO bean);

}
