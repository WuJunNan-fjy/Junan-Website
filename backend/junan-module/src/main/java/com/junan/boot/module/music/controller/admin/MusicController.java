package com.junan.boot.module.music.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.music.controller.admin.vo.MusicPageReqVO;
import com.junan.boot.module.music.controller.admin.vo.MusicRespVO;
import com.junan.boot.module.music.controller.admin.vo.MusicSaveReqVO;
import com.junan.boot.module.music.service.MusicService;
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
@RequestMapping("/junan/music")
@Tag(name = "Admin - Music")
public class MusicController {

    @Resource
    private MusicService musicService;

    @GetMapping("/page")
    @Operation(summary = "music page")
    @PreAuthorize("@ss.hasPermission('junan:music:query')")
    public CommonResult<PageResult<MusicRespVO>> getMusicPage(@Valid MusicPageReqVO pageReqVO) {
        return success(musicService.getMusicPage(pageReqVO));
    }

    @GetMapping("/get")
    @Operation(summary = "get music")
    @Parameter(name = "id", description = "music id", required = true)
    @PreAuthorize("@ss.hasPermission('junan:music:query')")
    public CommonResult<MusicRespVO> getMusic(@RequestParam("id") Long id) {
        return success(musicService.getMusic(id));
    }

    @PostMapping("/create")
    @Operation(summary = "create music")
    @PreAuthorize("@ss.hasPermission('junan:music:create')")
    public CommonResult<Long> createMusic(@Valid @RequestBody MusicSaveReqVO createReqVO) {
        return success(musicService.createMusic(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "update music")
    @PreAuthorize("@ss.hasPermission('junan:music:update')")
    public CommonResult<Boolean> updateMusic(@Valid @RequestBody MusicSaveReqVO updateReqVO) {
        musicService.updateMusic(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "batch delete musics")
    @Parameter(name = "ids", description = "music id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:music:delete')")
    public CommonResult<Boolean> deleteMusic(@RequestParam("ids") List<Long> ids) {
        musicService.deleteMusic(ids);
        return success(true);
    }

}
