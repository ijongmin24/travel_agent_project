package com.ta.travel_agent.schedule.spot;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SpotOrderDTO {
    private int spotNo;
    private int order;
    private int s_no;
}
