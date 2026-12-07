package com.junan.boot.module.statistics.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Province View Count VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProvinceCountVO {

    @Schema(description = "province")
    private String province;

    @Schema(description = "view count")
    private Long count;

}
