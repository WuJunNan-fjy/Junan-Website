package com.junan.boot.module.message.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.message.controller.admin.vo.*;
import com.junan.boot.module.message.service.MessageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/message")
@Tag(name = "Admin - Message")
public class MessageController {

    @Resource
    private MessageService messageService;

    @GetMapping("/page")
    @Operation(summary = "message page")
    @PreAuthorize("@ss.hasPermission('junan:message:query')")
    public CommonResult<PageResult<MessageRespVO>> getMessagePage(@Valid MessagePageReqVO pageReqVO) {
        return success(messageService.getMessagePage(pageReqVO));
    }

    @PutMapping("/reply")
    @Operation(summary = "reply message")
    @PreAuthorize("@ss.hasPermission('junan:message:reply')")
    public CommonResult<Boolean> replyMessage(@Valid @RequestBody MessageReplyReqVO reqVO) {
        messageService.replyMessage(reqVO);
        return success(true);
    }

    @DeleteMapping
    @Operation(summary = "batch delete messages")
    @Parameter(name = "ids", description = "message id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:message:delete')")
    public CommonResult<Boolean> deleteMessage(@RequestParam("ids") List<Long> ids) {
        messageService.deleteMessage(ids);
        return success(true);
    }

    @PutMapping("/update-readed")
    @Operation(summary = "mark messages as read")
    @Parameter(name = "ids", description = "message id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:message:update')")
    public CommonResult<Boolean> updateMessageReaded(@RequestParam("ids") List<Long> ids) {
        messageService.updateMessageReaded(ids);
        return success(true);
    }

}
