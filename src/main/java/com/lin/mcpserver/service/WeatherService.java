package com.lin.mcpserver.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @author
 */
@Service
public class WeatherService {

    @Tool(description = "根据城市名称获取天气预报")
    public String getWeatherByCity(
            @ToolParam(description = "城市名称") String cityName) {
        System.out.println("我来查询了");
        // 这里可以是复杂的业务逻辑，例如调用第三方天气API
        Map<String, String> mockData = Map.of(
                "北京", "多云转晴，15~25°C，微风",
                "上海", "小雨，18~22°C，东南风3级",
                "深圳", "雷阵雨，25~32°C，南风2级"
        );
        return mockData.getOrDefault(cityName, "抱歉，暂未找到该城市的天气信息。");
    }


}
