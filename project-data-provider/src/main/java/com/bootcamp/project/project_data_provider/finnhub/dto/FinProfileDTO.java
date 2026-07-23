// package com.bootcamp.project.project_data_provider.finnhub.dto;

// import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
// import com.fasterxml.jackson.annotation.JsonProperty;
// import lombok.Getter;

// @Getter
// @JsonIgnoreProperties(ignoreUnknown = true) // Grok
// public class FinProfileDTO {
//   private String country;
//   private String currency;
//   private String estimateCurrency;
//   private String exchange;

//   @JsonProperty("finnhubIndustry") // Grok
//   private String finnhubIndustry;
//   private String ipo;
//   private String logo;

//   @JsonProperty("marketCapitalization") // Grok
//   private Double marketCapitalization;
//   private String name;
//   private String phone;

//   @JsonProperty("shareOutstanding") // Grok
//   private Double shareOutstanding;
//   private String ticker;
//   private String weburl;

//   // Grok 建議增加 toString() 方法方便除錯
//   @Override
//   public String toString() {
//     return "FinProfileDTO{" + "ticker='" + ticker + '\'' + ", name='" + name
//         + '\'' + ", marketCapitalization=" + marketCapitalization + '}';
//   }
// }

// new from Grok as below
package com.bootcamp.project.project_data_provider.finnhub.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)  // 忽略多餘欄位
public class FinProfileDTO {

    private String country;
    private String currency;
    private String estimateCurrency;
    private String exchange;

    @JsonProperty("finnhubIndustry")
    private String finnhubIndustry;

    private String ipo;
    private String logo;

    @JsonProperty("marketCapitalization")
    private Double marketCapitalization;

    private String name;
    private String phone;

    @JsonProperty("shareOutstanding")
    private Double shareOutstanding;

    private String ticker;
    private String weburl;
}