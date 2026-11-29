package com.ta.travel_agent.schedule.spot;

import com.google.gson.Gson;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.text.SimpleDateFormat;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleSpotDTO {
    //SPOT
    private int spot_no;
    private String spot_name;
    private String spot_address;
    private double spot_latitude ;
    private double spot_longitude;
    private String spot_spotcode;
    private String spot_phone;
    private String spot_postal;
    private String spot_category;
    private String spot_subcategory;

    //SCHEDULE_PLACE
    private int s_p_visit_order;
    private int s_p_price;

    //SCHEDULE
    private int s_no;
    private Date s_date;
    private int s_day;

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
}
