package com.junan.boot.module.message.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.message.controller.admin.vo.MessageSubmitReqVO;
import com.junan.boot.module.message.controller.app.vo.MessagePublicRespVO;
import com.junan.boot.module.message.service.MessageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/message")
@Tag(name = "App - Message")
public class AppMessageController {

    @Resource
    private MessageService messageService;

    @PostMapping("/submit")
    @Operation(summary = "submit message")
    @PermitAll
    public CommonResult<Long> submitMessage(@Valid @RequestBody MessageSubmitReqVO reqVO) {
        return success(messageService.submitMessage(reqVO));
    }

    @GetMapping("/list")
    @Operation(summary = "public replied message list")
    @PermitAll
    public CommonResult<List<MessagePublicRespVO>> getMessageList(
            @RequestParam(value = "type", required = false) String type) {
        return success(messageService.getMessagePublicList(type));
    }

}
