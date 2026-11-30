select * From SPOT;

select * from TRAVEL;

select *
from travel, region
where t_r_no = r_no
  and t_u_id = 'bo';

select * from SCHEDULE;

select * from SCHEDULE_PLACE;

insert into SCHEDULE_PLACE values(SCHEDULE_PLACE_SEQ.nextval, 1, 45, 1, 0);
insert into SCHEDULE_PLACE values(SCHEDULE_PLACE_SEQ.nextval, 1, 46, 2, 0);

select *
from schedule_place, spot, schedule
where s_p_spot_no = spot_no
  and s_no = s_p_s_no
  and s_t_no = 1;

select * from region;