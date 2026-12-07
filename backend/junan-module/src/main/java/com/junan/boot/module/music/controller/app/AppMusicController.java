package com.junan.boot.module.music.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.music.controller.app.vo.AppMusicRespVO;
import com.junan.boot.module.music.service.MusicService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/music")
@Tag(name = "App - Music")
public class AppMusicController {

    @Resource
    private MusicService musicService;

    @GetMapping("/list")
    @Operation(summary = "public visible music list (order by sort)")
    @PermitAll
    public CommonResult<List<AppMusicRespVO>> getMusicList() {
        return success(musicService.getMusicPublicList());
    }

}
