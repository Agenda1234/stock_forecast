package com.stock.forecast.entity.vo;

import lombok.Data;

@Data
public class StockVo {
    // 股票代码
    private String code;
    // 类型
    private String type;
    // 名称
    private String name;
    // 行业
    private Double price;
    // 昨日收盘价
    private Double yesterdayPrice;
    // 涨跌幅
    private String fluctuate;
    // 今日最高
    private Double todayMax;
    // 今日最低
    private Double todayMin;
    // 价格时间戳
    private Long priceDate;
    // 行业
    private String industry;
    // 总市值
    private String totalValue;
    // 市净率
    private String pb;
    // 股本回报率
    private String roe;
    // 每股净资产
    private String bvps;
    // 市盈率
    private String pes;
    // 市盈率 (动态)
    private String ped;
    // 市净率 (动态)
    private String pettm;
    // 52周最高
    private String high52w;
    // 52周最低
    private String low52w;
    // 静态分红日期
    private String dividendDate;
    // 股息
    private String dividend;
    // 实时股息率
    private String dy;
    // 5年平均股息
    private String fiveYearDy;
    // 3年平均股息
    private String threeYearDy;
    // 5年平均股本回报率
    private String fiveYearRoe;
    // 3年平均股本回报率
    private String threeYearRoe;
    // 总营业收入
    private String totalIncome;
    // 同期对比总营业收入
    private String incomeDiff;
    // 净利润
    private String totalProfits;
    // 同期对比净利润
    private String profitsDiff;
    // 报告期
    private String report;
    // 股票类型
    private String stype;
    // 毛利率
    private String mll;
}