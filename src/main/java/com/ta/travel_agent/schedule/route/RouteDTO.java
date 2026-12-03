package com.ta.travel_agent.schedule.route;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RouteDTO {
    private int rt_no;
    private int rt_s_no;
    private int rt_spot_no_from;
    private int rt_spot_no_to;
    private String rt_distance;
    private String rt_duration;
    private String rt_transport_type;
    private int rt_price;
    private String rt_status;
}
