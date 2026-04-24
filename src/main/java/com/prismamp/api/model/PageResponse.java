package com.prismamp.api.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
public class PageResponse<T> {

  private List<T> content;
  private Integer totalPages;
  private Long totalElements;
  private PageableInfo pageable;

  @Getter
  @Setter
  @NoArgsConstructor
  @AllArgsConstructor
  public static class PageableInfo {
    private Integer page;
    private Integer size;
  }
}
