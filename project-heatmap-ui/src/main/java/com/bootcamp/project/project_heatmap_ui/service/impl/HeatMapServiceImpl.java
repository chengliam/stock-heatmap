// package com.bootcamp.project.project_heatmap_ui.service.impl;

// import java.util.Arrays;
// import java.util.List;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;
// import org.springframework.web.client.RestTemplate;
// import org.springframework.web.util.UriComponentsBuilder;
// import com.bootcamp.project.project_heatmap_ui.model.dto.HeatDTO;
// import com.bootcamp.project.project_heatmap_ui.model.dto.OHLCDTO;
// import com.bootcamp.project.project_heatmap_ui.model.dto.ProfileDTO;
// import com.bootcamp.project.project_heatmap_ui.service.HeatMapService;

// @Service
// public class HeatMapServiceImpl implements HeatMapService {
//   @Autowired
//   private RestTemplate restTemplate;

//   @Override
//   public List<HeatDTO> getHeatMap() {
//     String url = UriComponentsBuilder.newInstance() //
//         .scheme("http") //
//         .host("stock-data-app:8091/heatmap/stock/realtime/data") //
//         .build() //
//         .toUriString();
//     System.out.println("stock-data heatmap url=" + url);
//     return Arrays.asList(this.restTemplate.getForObject(url, HeatDTO[].class));
//   }

//   @Override
//   public List<OHLCDTO> getOHLC(Long stockId) {
//     String url = UriComponentsBuilder.newInstance() //
//         .scheme("http") //
//         .host("stock-data-app:8091/heatmap/stock/history/candlesticks") //
//         .queryParam("id", stockId) //
//         .build() //
//         .toUriString();
//     System.out.println("stock-data ohlc url=" + url);
//     return Arrays.asList(this.restTemplate.getForObject(url, OHLCDTO[].class));
//   }

//   @Override
//   public ProfileDTO getProfile(Long stockId) {
//     String url = UriComponentsBuilder.newInstance() //
//         .scheme("http") //
//         .host("stock-data-app:8091/heatmap/stock/profile") //
//         .queryParam("id", stockId) //
//         .build() //
//         .toUriString();
//     System.out.println("stock-data ohlc url=" + url);
//     return this.restTemplate.getForObject(url, ProfileDTO.class);
//   }
// }

// new from Google as below
package com.bootcamp.project.project_heatmap_ui.service.impl;

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value; // 👈 補上這個 Import
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import com.bootcamp.project.project_heatmap_ui.model.dto.HeatDTO;
import com.bootcamp.project.project_heatmap_ui.model.dto.OHLCDTO;
import com.bootcamp.project.project_heatmap_ui.model.dto.ProfileDTO;
import com.bootcamp.project.project_heatmap_ui.service.HeatMapService;

@Service
public class HeatMapServiceImpl implements HeatMapService {
  @Autowired
  private RestTemplate restTemplate;

  // 👈 1. 動態讀取 application.yml 裡面的後端服務網址
  @Value("${stock-data-service.url}")
  private String stockDataServiceUrl;

  @Override
  public List<HeatDTO> getHeatMap() {
    // 👈 2. 重構熱力圖數據 URL
    String url = UriComponentsBuilder.fromHttpUrl(stockDataServiceUrl)
        .path("/heatmap/stock/realtime/data")
        .build()
        .toUriString();
    System.out.println("stock-data heatmap url=" + url);
    return Arrays.asList(this.restTemplate.getForObject(url, HeatDTO[].class));
  }

  @Override
  public List<OHLCDTO> getOHLC(Long stockId) {
    // 👈 3. 重構 K 線數據 URL
    String url = UriComponentsBuilder.fromHttpUrl(stockDataServiceUrl)
        .path("/heatmap/stock/history/candlesticks")
        .queryParam("id", stockId)
        .build()
        .toUriString();
    System.out.println("stock-data ohlc url=" + url);
    return Arrays.asList(this.restTemplate.getForObject(url, OHLCDTO[].class));
  }

  @Override
  public ProfileDTO getProfile(Long stockId) {
    // 👈 4. 重構公司簡介 URL
    String url = UriComponentsBuilder.fromHttpUrl(stockDataServiceUrl)
        .path("/heatmap/stock/profile")
        .queryParam("id", stockId)
        .build()
        .toUriString();
    System.out.println("stock-data profile url=" + url); // 順手把原本印錯的 ohlc 改成 profile
    return this.restTemplate.getForObject(url, ProfileDTO.class);
  }
}
