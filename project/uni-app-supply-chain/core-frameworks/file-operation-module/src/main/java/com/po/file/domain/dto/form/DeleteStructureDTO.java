package com.po.file.domain.dto.form;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public class DeleteStructureDTO {

    @NotEmpty
    @Valid
    private List<DeleteStructureItemDTO> list;

    private String path;

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public List<DeleteStructureItemDTO> getList() {
        return list;
    }

    public void setList(List<DeleteStructureItemDTO> list) {
        this.list = list;
    }
}
