package com.po.file.domain.dto.form;


import com.po.context.config.validate.custom.IntListValue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class DeleteStructureItemDTO {

    @NotBlank
    private Long id;

    @NotNull
    @IntListValue(values = {0,1},message = "该字段只能传0, 1")
    private Integer type;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }
}
