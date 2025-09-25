package com.bootcamp.project.project_stock_data.service;

import java.util.List;
import com.bootcamp.project.project_stock_data.entity.OHLCEntity;

public interface OHLCService {
  List<OHLCEntity> getOHLCs(Long stockId);
}
