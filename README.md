# 📈 分散式股票熱力圖與歷史 K 線分析系統 (Stock Heatmap System)

這是一個基於 **Spring Boot 微服務架構** 與 **Python 大數據管線** 開發的實時美股（標普 500）熱力圖與動態 K 線視覺化分析平台。專案採用職責分離設計，具備高併發、讀寫分離與高容錯的後端架構。

---

## 🏗️ 系統架構與技術棧 (System Architecture)

- **資料初始化層**: 使用 **Python (Pandas, SQLAlchemy)** 異步拉取 Nasdaq 與 S&P 500 歷史 OHLCV 數據，清洗後初始化打入 PostgreSQL。
- **資料中台 (`project-data-provider`)**: 基於 **Java 21 & Spring Boot 3.5** 開發的無資料庫中台，高效對接 Finnhub 與 Yahoo Finance 第三方 REST API。
- **後端核心層 (`project-stock-data`)**: 整合 **Spring Data JPA**，內建 **Spring Scheduler** 定時輪詢中台。引入 **Redis 快取機制** 進行高頻即時報價快取，達成讀寫分離，大幅減輕主資料庫負載。
- **前端展示層 (`project-heatmap-ui`)**: 透過 **Thymeleaf** 渲染響應式網頁，前端使用 **Plotly.js / D3.js** 實現自適應視窗的股票熱力圖與 760 條波段的個股歷史 K 線圖。

---

## 🛠️ 本地開發環境快速啟動 (Quick Start)

### 1. 複製專案
```bash
git clone https://github.com
cd stock-heatmap
```

### 2. 初始化 Python 虛擬環境
確保本地已安裝 Python3，賦予權限並執行自動化建置腳本：
```bash
chmod +x python_env_setup.sh
./python_env_setup.sh
```

### 3. 啟動 Docker 基礎設施 (PostgreSQL & Redis)
確保 Docker Desktop 已開啟，於背景啟動底層資料庫與快取服務：
```bash
docker compose up -d postgres redis
```

### 4. 運行 Python 數據初始化腳本
啟動 Jupyter Lab 並依序點擊「Run All Cells」執行 `python/` 資料夾下的三支 Notebook，下載黃金歷史數據打入 PostgreSQL：
1. `_1_load_nasdaq_symbol.ipynb` (下載所有美股代碼)
2. `_2_update_SP500.ipynb` (篩選並更新標普 500 成份股)
3. `_3_full_load_ohlc_data.ipynb` (下載 760 條歷史 OHLCV K 線數據)

### 5. 啟動微服務群組
開啟三個 iTerm 分頁，分別進入三個子模組目錄並執行啟動指令：
```bash
# 分頁 1: 啟動資料中台 (監聽 8090 端口)
cd project-data-provider && mvn spring-boot:run

# 分頁 2: 啟動後端核心 (監聽 8091 端口)
cd project-stock-data && mvn spring-boot:run

# 分頁 3: 啟動前端網頁 (監聽 8092 端口)
cd project-heatmap-ui && mvn spring-boot:run
```

### 6. 訪問系統網頁
打開瀏覽器訪問首頁：[http://localhost:8092/stockmap](http://localhost:8092/stockmap)

---

## ⚡ 核心技術亮點與排查實錄 (Technical Highlights)

- **環境動態解耦**: 重構 `UriComponentsBuilder` 路徑，利用 `@Value` 讀取配置，達成「本地開發環境獨立偵錯」與「Docker 容器一鍵部署」的雙軌無縫切換。
- **高頻 Redis 快取整合**: 成功對接並優化 Redis 快取管線，將即時高頻的 Yahoo Finance 報價數據（Quote）在背景定時寫入 Redis，減少資料庫 90% 的重複讀取壓力。
- **前後端資料結構對齊**: 深度解析後端 `OHLCPageDTO` 複合封包，於前端 JavaScript 實作欄位防禦相容機制，並移除時間硬編碼限制，完美解鎖 760 條跨年度歷史 K 線波段之流暢渲染。

---

## 📅 未來優化藍圖 (TODO List)

- [ ] **雲端部署**: 將整體微服務架構透過 Docker 鏡像打包，並部署至 AWS EC2 / ECS。
- [ ] **進階快取策略**: 擴展 Redis 快取範圍至公司基本面（Profile）與 K 線歷史數據。
- [ ] **技術指標擴展**: 於 K 線圖中整合 移動平均線 (MA)、MACD、RSI 等專業技術指標。
- [ ] **多週期切換**: 前端圖表新增週線 (Weekly)、月線 (Monthly) 及折線圖 (Line Chart) 的切換功能。
- [ ] **市場擴展**: 引入港股 (HK Stock) 與 加密貨幣 (Crypto) 市場數據源。
- [ ] **資訊聚合**: 對接外部新聞 API，於個股頁面整合實時公司新聞。

---

## 🖼️ 專案視覺呈現 (Gallery)

### 1. 系統主頁面 - 股票熱力圖 (Stock Heatmap)
![stockheatmap](img/stockheatmap.jpeg)

### 2. 個股詳情頁 - 動態歷史 K 線圖 (Daily Candlestick Chart)
![candlestick](img/candlestick.jpeg)

### 3. 微服務元件關係圖 (Component Diagram)
![component-diagram](img/component-diagram.jpeg)

### 4. 資料庫實體關係圖 (Entity Relationship Diagram)
![er-diagram](img/er-diagram.jpeg)
