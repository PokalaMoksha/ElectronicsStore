package com.lcdw.electronic.store.electronicstore.controllers;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PageableResponse<T>{
    public List<T>content;
    public int pageNumber;
    public int pageSize;
    public long totalElements;
    public long totalPages;
    public boolean lastPage;
}
