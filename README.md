# final-project-2504

### 1. Clone the project
- git clone git@github.com:bootcamp2504/final-project.git
### 2. Create Python Env
- source python_env_setup.sh
### 3. Environment Check
- Install PostgreSQL for Database, Docker Deskstop for Docker Env
- Make sure Database is created - bootcamp2504
### 4. Run Docker Env
- source docker_env_setup.sh (After the app is running, the tables will be created)
### 5. Run Python Setup Script
- 1. Load All Nasdaq & NYSE Symbols
  - Run all script in "_1_load_nasdaq_symbol.ipynb"
- 2. Load S&P 500 (Stock Heatmap use S&P500 only)
  - Run all script in "_2_update_SP500.ipynb"
- 3. Load OHLC data (Update end_unix_date for latest data)
  - Run all script in "_3_full_load_ohlc_data.ipynb"

### TODO
- Launch to AWS
- Add Redis
  - Profile Data
  - History Data (Candlestick)
- Chart Update: 
  - Add Moving Average, MACD, etc.
  - Add Weekly, Monthly
  - Add Line Chart
- Add HK Stock, Crypto Market for Heatmap
- Leverage more external API, i.e. Company News, etc.

Main Page - Stock Heatmap
![stockheatmap](img/stockheatmap.jpeg)
Daily Candlestick per stock
![candlestick](img/candlestick.jpeg)
Component Diagram
![component-diagram](img/component-diagram.jpeg)
Entity Relationship Diagram
![er-diagram](img/er-diagram.jpeg)
