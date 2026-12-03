package com.ta.travel_agent.schedule.spot;

import com.google.gson.Gson;
import com.ta.travel_agent.schedule.route.RouteDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScheduleDTO {
    //SCHEDULE
    private int s_no;
    private int s_t_no;
    private Date s_date;
    private int s_day;
    private int s_price; // 날짜별 총액

    private List<SpotDTO> spotList;

    private List<RouteDTO> routeList;

    private String toDataString(Date date) {
        String dateStr = new SimpleDateFormat("yyyy-MM-dd").format(date);

        return dateStr;
    }

    public String toJSON() {
        Gson gson = new Gson();
        return gson.toJson(this);
    }

    public String getS_date(){
        return toDataString(s_date);
    }

    public Date getDate(){
        return s_date;
    }
}
