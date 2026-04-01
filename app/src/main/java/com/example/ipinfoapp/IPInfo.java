package com.example.ipinfoapp;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * IP信息数据模型
 */
public class IPInfo {
    private String query;        // IP地址
    private String status;       // 状态
    private String country;      // 国家
    private String countryCode;  // 国家代码
    private String region;       // 省份/地区
    private String regionName;   // 省份/地区全名
    private String city;         // 城市
    private String zip;          // 邮编
    private double lat;          // 纬度
    private double lon;          // 经度
    private String timezone;     // 时区
    private String isp;          // 运营商
    private String org;          // 组织
    private String as;           // ASN信息
    private boolean mobile;      // 是否移动网络
    private boolean proxy;       // 是否代理
    private boolean hosting;     // 是否托管

    // Getters
    public String getQuery() { return query; }
    public String getStatus() { return status; }
    public String getCountry() { return country; }
    public String getCountryCode() { return countryCode; }
    public String getRegion() { return region; }
    public String getRegionName() { return regionName; }
    public String getCity() { return city; }
    public String getZip() { return zip; }
    public double getLat() { return lat; }
    public double getLon() { return lon; }
    public String getTimezone() { return timezone; }
    public String getIsp() { return isp; }
    public String getOrg() { return org; }
    public String getAs() { return as; }
    public boolean isMobile() { return mobile; }
    public boolean isProxy() { return proxy; }
    public boolean isHosting() { return hosting; }

    // Setters
    public void setQuery(String query) { this.query = query; }
    public void setStatus(String status) { this.status = status; }
    public void setCountry(String country) { this.country = country; }
    public void setCountryCode(String countryCode) { this.countryCode = countryCode; }
    public void setRegion(String region) { this.region = region; }
    public void setRegionName(String regionName) { this.regionName = regionName; }
    public void setCity(String city) { this.city = city; }
    public void setZip(String zip) { this.zip = zip; }
    public void setLat(double lat) { this.lat = lat; }
    public void setLon(double lon) { this.lon = lon; }
    public void setTimezone(String timezone) { this.timezone = timezone; }
    public void setIsp(String isp) { this.isp = isp; }
    public void setOrg(String org) { this.org = org; }
    public void setAs(String as) { this.as = as; }
    public void setMobile(boolean mobile) { this.mobile = mobile; }
    public void setProxy(boolean proxy) { this.proxy = proxy; }
    public void setHosting(boolean hosting) { this.hosting = hosting; }

    /**
     * 获取格式化的经纬度
     */
    public String getFormattedLocation() {
        if (lat == 0 && lon == 0) return "--";
        return String.format(Locale.getDefault(), "%.4f, %.4f", lat, lon);
    }

    /**
     * 获取IP版本判断
     */
    public String getIPVersion() {
        if (query == null || query.isEmpty()) return "--";
        return query.contains(":") ? "IPv6" : "IPv4";
    }

    /**
     * 获取ASN短格式
     */
    public String getShortASN() {
        if (as == null || as.isEmpty()) return "--";
        // 提取ASN编号，如 "AS4134 China Telecom" -> "AS4134"
        String[] parts = as.split(" ");
        if (parts.length > 0) {
            return parts[0];
        }
        return as;
    }
}
