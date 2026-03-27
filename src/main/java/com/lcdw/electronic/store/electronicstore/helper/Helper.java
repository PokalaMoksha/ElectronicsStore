package com.lcdw.electronic.store.electronicstore.helper;

import com.lcdw.electronic.store.electronicstore.controllers.PageableResponse;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.stream.Collectors;

public class Helper {

public static <U,V>PageableResponse<V> getPageableResponse(Page<U>page,Class<V>type)
{
    List<U>entity=page.getContent();
    List<V>dtosList=entity.stream().map(object->new ModelMapper().map(object,type)).collect(Collectors.toList());
    PageableResponse pageableResponse=new PageableResponse();
    pageableResponse.setContent(dtosList);
    pageableResponse.setPageNumber(page.getNumber());
    pageableResponse.setPageSize(page.getSize());
    pageableResponse.setTotalElements(page.getTotalElements());
    pageableResponse.setTotalPages(page.getTotalPages());
    pageableResponse.setLastPage(page.isLast());
    return pageableResponse;

}
}
