insert into BIG_AREA values (BIG_AREA_SEQ.nextval,1,'홋카이도','홋카이도','홋카이도');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,2,'아오모리','아오모리','아오모리');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,3,'이와테','이와테','이와테');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,4,'미야기','미야기','미야기');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,5,'아키타','아키타','아키타');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,6,'야마가타','야마가타','야마가타');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,7,'후쿠시마','후쿠시마','후쿠시마');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,8,'이바라키','이바라키','이바라키');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,9,'도치기','도치기','도치기');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,10,'군마','군마','군마');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,11,'사이타마','사이타마','사이타마');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,12,'지바','지바','지바');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,13,'도쿄','도쿄','도쿄');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,14,'가나가와','가나가와','가나가와');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,15,'니가타','니가타','니가타');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,16,'도야마','도야마','도야마');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,17,'이시카와','이시카와','이시카와');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,18,'후쿠이','후쿠이','후쿠이');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,19,'야마나시','야마나시','야마나시');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,20,'나가노','나가노','나가노');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,21,'기후','기후','기후');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,22,'시즈오카','시즈오카','시즈오카');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,23,'아이치','아이치','아이치');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,24,'미에','미에','미에');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,25,'시가','시가','시가');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,26,'교토','교토','교토');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,27,'오사카','오사카','오사카');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,28,'효고','효고','효고');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,29,'나라','나라','나라');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,30,'와카야마','와카야마','와카야마');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,31,'돗토리','돗토리','돗토리');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,32,'시마네','시마네','시마네');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,33,'오카야마','오카야마','오카야마');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,34,'히로시마','히로시마','히로시마');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,35,'야마구치','야마구치','야마구치');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,36,'도쿠시마','도쿠시마','도쿠시마');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,37,'가가와','가가와','가가와');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,38,'에히메','에히메','에히메');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,39,'고치','고치','고치');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,40,'후쿠오카','후쿠오카','후쿠오카');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,41,'사가','사가','사가');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,42,'나가사키','나가사키','나가사키');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,43,'구마모토','구마모토','구마모토');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,44,'오이타','오이타','오이타');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,45,'미야자키','미야자키','미야자키');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,46,'가고시마','가고시마','가고시마');
insert into BIG_AREA values (BIG_AREA_SEQ.nextval,47,'오키나와','오키나와','오키나와');

select * from BIG_AREA;


update BIG_AREA
set BA_INFO = '일본 최북단에 위치한 홋카이도는 광활한 자연경관과 사계절의 매력을 느낄 수 있는 대표적인 여행지입니다
겨울에는 삿포로 눈 축제와 새하얀 설경을, 여름에는 후라노와 비에이의 아름다운 꽃밭을 만날 수 있으며 신선한 해산물과 유제품, 풍부한 먹거리로도 유명합니다'
where BA_R_NO = 1;

update BIG_AREA
set BA_INFO = '일본 혼슈 최북단에 위치한 아오모리는 아름다운 자연과 풍부한 전통문화를 간직한 지역입니다
세계적으로 유명한 아오모리 사과를 비롯해 히로사키성의 벚꽃과 네부타 축제, 오이라세 계류 등 계절마다 색다른 풍경과 볼거리를 즐길 수 있습니다'
where BA_R_NO = 2;

update BIG_AREA
set BA_INFO = '일본 도호쿠 지방에 위치한 이와테는 웅장한 산과 아름다운 해안선, 깊은 역사를 간직한 지역입니다
세계문화유산 히라이즈미의 주손지와 겐비케이 계곡, 산리쿠 해안 등 자연과 역사가 어우러진 명소가 많으며 지역 특유의 소박한 먹거리도 매력적입니다'
where BA_R_NO = 3;

update BIG_AREA
set BA_INFO = '미야기는 도호쿠 지방의 중심 도시인 센다이를 품고 있는 지역으로 도시의 편리함과 아름다운 자연을 함께 즐길 수 있습니다
일본 3대 절경으로 꼽히는 마쓰시마와 센다이성터, 조젠지도리 등 볼거리가 풍부하며 규탄과 즌다모치 같은 지역 특산 먹거리도 유명합니다'
where BA_R_NO = 4;

update BIG_AREA
set BA_INFO = '아키타는 일본 특유의 전통적인 분위기와 아름다운 자연을 느낄 수 있는 도호쿠 지방의 대표 여행지입니다
겨울에는 다자와호와 뉴토 온천마을의 설경이 아름답고, 여름에는 간토 축제와 전통문화 행사가 펼쳐집니다
아키타 쌀과 기리탄포 나베 등 향토 음식도 빼놓을 수 없는 매력입니다'
where BA_R_NO = 5;

update BIG_AREA
set BA_INFO = '야마가타는 웅장한 산과 온천, 풍부한 농산물로 유명한 자연 친화적인 지역입니다
긴잔 온천의 고즈넉한 거리와 자오의 아름다운 수빙, 야마데라의 산악 사찰 등 계절마다 특별한 풍경을 만날 수 있습니다
체리와 라멘, 지역 특산 과일을 맛보는 즐거움도 가득합니다'
where BA_R_NO = 6;

update BIG_AREA
set BA_INFO = '후쿠시마는 아름다운 산과 호수, 온천마을이 조화를 이루는 일본 도호쿠 지방의 매력적인 지역입니다
이나와시로호와 고시키누마의 신비로운 자연경관, 아이즈와카마쓰의 역사적인 거리 등 다양한 관광명소가 있습니다
계절마다 변화하는 풍경과 지역 특산 과일, 향토 음식을 함께 즐기기 좋습니다'
where BA_R_NO = 7;

update BIG_AREA
set BA_INFO = '이바라키는 도쿄에서 비교적 가까운 거리에 위치하면서도 아름다운 자연과 여유로운 여행을 즐길 수 있는 지역입니다
국영 히타치 해변공원의 네모필라와 코키아 풍경이 특히 유명하며 가이라쿠엔의 매화와 오아라이 해안 등 계절별 볼거리도 풍부합니다
신선한 해산물과 지역 농산물도 매력적인 여행 요소입니다'
where BA_R_NO = 8;

update BIG_AREA
set BA_INFO = '도치기는 세계문화유산과 아름다운 자연, 온천을 함께 즐길 수 있는 지역입니다
닛코 도쇼구와 주젠지호, 게곤 폭포 등 역사와 자연이 어우러진 관광명소가 많으며 일본 전통 건축의 아름다움도 느낄 수 있습니다
기누가와 온천과 우쓰노미야 교자 등 지역을 대표하는 먹거리와 휴식 공간도 유명합니다'
where BA_R_NO = 9;

update BIG_AREA
set BA_INFO = '군마는 일본을 대표하는 온천 여행지와 웅장한 산악 풍경으로 유명한 지역입니다
구사쓰 온천과 이카호 온천 등 개성 있는 온천마을이 자리하고 있으며 시라네산과 오제 국립공원 등 자연을 만끽할 수 있는 명소도 많습니다
여유로운 휴식과 자연 속 힐링을 원하는 여행객에게 추천하는 지역입니다'
where BA_R_NO = 10;

update BIG_AREA
set BA_INFO = '사이타마는 도쿄와 인접해 있어 접근성이 좋으면서도 일본의 전통적인 거리와 자연을 경험할 수 있는 지역입니다
가와고에의 옛 거리에는 에도 시대의 정취가 남아 있으며 지치부와 나가토로에서는 아름다운 계곡과 산악 풍경을 만날 수 있습니다
도심 관광과 한적한 근교 여행을 함께 즐기기 좋은 곳입니다'
where BA_R_NO = 11;

update BIG_AREA
set BA_INFO = '지바는 태평양과 도쿄만을 접하고 있어 아름다운 해안 풍경과 다양한 해양 관광을 즐길 수 있는 지역입니다
도쿄 디즈니 리조트와 나리타산 신쇼지, 구주쿠리 해안 등 유명 관광지가 있으며 신선한 해산물과 해안 드라이브도 매력적입니다
도쿄 근교에서 색다른 여행을 경험하고 싶을 때 방문하기 좋은 곳입니다'
where BA_R_NO = 12;

update BIG_AREA
set BA_INFO = '도쿄는 일본의 수도이자 세계적인 대도시로 현대적인 도시문화와 오랜 전통이 공존하는 대표적인 여행지입니다
신주쿠와 시부야의 화려한 쇼핑거리, 아사쿠사와 우에노의 역사적인 명소, 긴자와 오모테산도의 세련된 거리까지 다양한 매력을 경험할 수 있습니다
일본의 최신 유행과 맛있는 음식, 독특한 문화를 한곳에서 즐길 수 있는 지역입니다'
where BA_R_NO = 13;

update BIG_AREA
set BA_INFO = '가나가와는 도쿄와 가까운 곳에 위치하며 세련된 항구 도시와 전통적인 관광지가 조화를 이루는 지역입니다
요코하마의 아름다운 야경과 차이나타운, 가마쿠라의 대불과 사찰, 하코네의 온천과 후지산 전망 등 다채로운 볼거리가 있습니다
도시 관광부터 자연 속 휴식까지 폭넓은 여행을 즐길 수 있습니다'
where BA_R_NO = 14;

update BIG_AREA
set BA_INFO = '니가타는 일본해를 접한 지역으로 풍부한 자연과 신선한 먹거리, 아름다운 설경으로 유명합니다
일본을 대표하는 쌀과 사케의 산지이며 겨울에는 에치고유자와를 비롯한 유명 스키장에서 눈을 즐길 수 있습니다
사도섬의 아름다운 해안과 역사적인 풍경, 신선한 해산물까지 다양한 매력을 경험할 수 있습니다'
where BA_R_NO = 15;

update BIG_AREA
set BA_INFO = '도야마는 웅장한 일본 알프스의 자연과 아름다운 해안 풍경을 동시에 만날 수 있는 지역입니다
다테야마 구로베 알펜루트의 거대한 설벽과 구로베 협곡의 절경이 유명하며 계절마다 변화하는 산악 풍경이 인상적입니다
도야마만에서 잡히는 신선한 해산물과 전통적인 향토 음식도 여행의 즐거움을 더해줍니다'
where BA_R_NO = 16;

update BIG_AREA
set BA_INFO = '이시카와는 일본의 전통문화와 예술, 역사적인 건축물이 잘 보존된 지역입니다
가나자와의 겐로쿠엔과 히가시차야 거리에서는 일본 특유의 고즈넉한 분위기를 느낄 수 있으며 전통 금박 공예와 도자기 문화도 유명합니다
노토 반도의 아름다운 해안과 신선한 해산물까지 함께 즐길 수 있는 매력적인 여행지입니다'
where BA_R_NO = 17;

update BIG_AREA
set BA_INFO = '후쿠이는 일본 혼슈 중부에 위치한 지역으로 아름다운 해안과 역사적인 사찰, 독특한 자연경관을 자랑합니다
도진보 절벽의 웅장한 풍경과 에이헤이지 사찰의 고즈넉한 분위기, 후쿠이 현립 공룡박물관 등 다양한 관광명소가 있습니다
신선한 해산물과 에치젠 게, 전통 소바 등 지역 먹거리도 유명합니다'
where BA_R_NO = 18;

update BIG_AREA
set BA_INFO = '야마나시는 일본을 대표하는 후지산의 아름다운 풍경을 가까이에서 감상할 수 있는 지역입니다
가와구치호와 야마나카호 주변에서는 후지산의 사계절 풍경을 즐길 수 있으며 후지큐 하이랜드와 하이킹 명소도 인기가 많습니다
일본 최고의 포도 산지 중 하나로 복숭아와 와인 등 풍부한 과일과 먹거리도 매력적입니다'
where BA_R_NO = 19;

update BIG_AREA
set BA_INFO = '나가노는 일본 알프스의 웅장한 산악 풍경과 맑은 자연환경으로 유명한 지역입니다
하쿠바와 시가고원 등 세계적으로 알려진 스키장이 있으며 젠코지 사찰과 마쓰모토성 등 역사적인 관광명소도 풍부합니다
가미코치의 아름다운 계곡과 온천마을에서는 사계절 내내 특별한 자연의 매력을 느낄 수 있습니다'
where BA_R_NO = 20;

update BIG_AREA
set BA_INFO = '기후는 일본의 전통적인 풍경과 아름다운 자연을 동시에 경험할 수 있는 지역입니다
세계문화유산으로 지정된 시라카와고의 갓쇼즈쿠리 마을과 옛 거리의 정취가 남아 있는 다카야마가 대표적인 관광명소입니다
게로 온천과 나가라강의 전통 우카이 어업 등 일본의 옛 문화와 여유로운 여행을 즐기기 좋습니다'
where BA_R_NO = 21;

update BIG_AREA
set BA_INFO = '시즈오카는 후지산과 태평양의 아름다운 풍경을 함께 감상할 수 있는 일본의 대표적인 자연 관광지입니다
후지산을 배경으로 펼쳐지는 미호노마쓰바라와 이즈 반도의 해안 절경, 아타미와 이토의 온천마을이 유명합니다
일본을 대표하는 녹차 산지이기도 하며 신선한 해산물과 지역 특산 먹거리도 풍부합니다'
where BA_R_NO = 22;

update BIG_AREA
set BA_INFO = '아이치는 일본 중부 지방의 중심 지역으로 나고야를 중심으로 발전한 산업과 문화의 도시입니다
나고야성 및 아쓰타 신궁과 같은 역사적인 명소가 있으며 도요타 산업기술기념관과 지브리 파크 등 현대적인 관광지도 인기가 많습니다
미소카쓰와 히쓰마부시, 테바사키 등 독특한 나고야 음식도 꼭 경험해 볼 만합니다'
where BA_R_NO = 23;

update BIG_AREA
set BA_INFO = '미에는 일본의 대표적인 신사인 이세 신궁과 아름다운 해안 풍경을 간직한 지역입니다
이세시마 지역에서는 풍부한 해산물과 진주 문화를 경험할 수 있으며 나바나노사토의 꽃과 일루미네이션도 유명합니다
일본 전통문화와 자연, 맛있는 해산물을 함께 즐기기에 좋은 여행지입니다'
where BA_R_NO = 24;

update BIG_AREA
set BA_INFO = '시가는 일본 최대의 호수인 비와호를 중심으로 아름다운 자연과 역사적인 명소가 어우러진 지역입니다
호수 주변에서는 유람선과 수상 레저를 즐길 수 있으며 히코네성과 오미하치만의 전통적인 거리에서는 일본의 옛 정취를 느낄 수 있습니다
교토와 가까워 함께 여행하기에도 편리하며 오미규 등 지역 특산 음식도 유명합니다'
where BA_R_NO = 25;

update BIG_AREA
set BA_INFO = '교토는 오랜 세월 일본의 수도였던 도시로 일본 전통문화와 역사를 가장 깊이 경험할 수 있는 대표적인 관광지입니다
기요미즈데라와 금각사, 후시미이나리 신사 등 유명한 사찰과 신사가 곳곳에 자리하고 있으며 기온과 아라시야마에서는 아름다운 전통 거리와 자연을 만날 수 있습니다
일본식 정원과 다도, 전통 요리 등 고유한 문화를 경험하기 좋은 지역입니다'
where BA_R_NO = 26;

update BIG_AREA
set BA_INFO = '오사카는 활기찬 도시 분위기와 풍부한 먹거리, 쇼핑과 엔터테인먼트가 발달한 일본 대표 관광도시입니다
도톤보리와 신사이바시에서는 화려한 간판과 다양한 먹거리를 즐길 수 있으며 오사카성, 유니버설 스튜디오 재팬 등 인기 관광지도 많습니다
타코야키와 오코노미야키 등 일본의 대표적인 길거리 음식을 맛볼 수 있는 미식의 도시이기도 합니다'
where BA_R_NO = 27;

update BIG_AREA
set BA_INFO = '효고는 세련된 항구 도시와 일본 전통문화, 온천 관광을 모두 경험할 수 있는 지역입니다
고베에서는 이국적인 거리와 아름다운 항구 야경을 감상할 수 있으며 히메지성은 일본을 대표하는 역사적인 성곽으로 유명합니다
아리마 온천과 다케다성터 등 다양한 관광명소가 있고 고베규를 비롯한 풍부한 먹거리도 매력적입니다'
where BA_R_NO = 28;

update BIG_AREA
set BA_INFO = '나라는 일본의 고대 수도였던 지역으로 오랜 역사와 전통문화가 잘 보존되어 있는 곳입니다
나라공원에서는 자유롭게 거니는 사슴을 만날 수 있으며 도다이지와 가스가타이샤 등 역사적인 사찰과 신사가 유명합니다
고즈넉한 옛 거리와 일본 전통 건축물, 아름다운 자연 속에서 여유로운 여행을 즐길 수 있습니다'
where BA_R_NO = 29;

update BIG_AREA
set BA_INFO = '와카야마는 태평양을 따라 펼쳐진 아름다운 해안과 깊은 산속의 자연, 온천이 매력적인 지역입니다
세계유산 구마노 고도와 신비로운 분위기의 나치 폭포, 고야산의 사찰 등 역사와 자연을 느낄 수 있는 명소가 많습니다
시라하마 온천과 아름다운 해변, 신선한 참치와 감귤 등 지역 먹거리도 유명합니다'
where BA_R_NO = 30;

update BIG_AREA
set BA_INFO = '돗토리는 일본 혼슈 서부에 위치한 지역으로 독특한 사막 같은 풍경과 아름다운 해안이 유명합니다
일본 최대 규모의 돗토리 사구에서는 낙타 체험과 모래 언덕의 절경을 즐길 수 있으며 우라도메 해안과 다이센산 등 자연 관광지도 풍부합니다
배와 게 등 신선한 해산물도 유명해 자연과 미식을 함께 즐기기 좋은 지역입니다'
where BA_R_NO = 31;

update BIG_AREA
set BA_INFO = '시마네는 일본의 신화와 전통문화가 깊이 남아 있는 지역으로 조용하고 고즈넉한 여행을 즐기기에 좋습니다
일본에서 손꼽히는 역사적인 신사인 이즈모타이샤와 아름다운 호수 풍경을 자랑하는 마쓰에성, 아다치 미술관 등이 대표적인 명소입니다
전통적인 일본의 분위기와 아름다운 자연을 천천히 경험할 수 있습니다'
where BA_R_NO = 32;

update BIG_AREA
set BA_INFO = '오카야마는 온화한 기후와 아름다운 자연, 역사적인 관광명소로 유명한 지역입니다
일본 3대 정원 중 하나인 고라쿠엔과 웅장한 오카야마성이 대표적인 볼거리이며 구라시키 미관지구에서는 흰 벽의 전통 건물과 운하가 어우러진 풍경을 감상할 수 있습니다
복숭아와 포도 등 고품질 과일의 산지로도 유명합니다'
where BA_R_NO = 33;

update BIG_AREA
set BA_INFO = '히로시마는 깊은 역사와 평화의 의미를 간직한 도시이자 아름다운 바다와 섬을 품은 여행지입니다
평화기념공원과 원폭돔에서는 역사적인 의미를 되새길 수 있으며 미야지마의 이쓰쿠시마 신사는 바다 위에 세워진 붉은 도리이로 유명합니다
히로시마식 오코노미야키와 굴 요리 등 다양한 지역 먹거리도 즐길 수 있습니다'
where BA_R_NO = 34;

update BIG_AREA
set BA_INFO = '야마구치는 혼슈 서쪽 끝에 위치한 지역으로 아름다운 바다와 독특한 자연경관, 역사적인 명소가 매력적입니다
푸른 바다 위를 가로지르는 쓰노시마 대교와 절벽 위에 자리한 모토노스미 신사, 아키요시다이 석회암 대지가 대표적인 관광지입니다
시모노세키의 복어 요리와 신선한 해산물도 유명해 자연과 미식을 함께 즐길 수 있습니다'
where BA_R_NO = 35;

update BIG_AREA
set BA_INFO = '도쿠시마는 시코쿠 동부에 위치한 지역으로 웅장한 자연과 독특한 전통문화가 매력적인 여행지입니다
나루토 해협의 거대한 소용돌이와 이야 계곡의 아름다운 산악 풍경이 유명하며 일본을 대표하는 전통 축제인 아와오도리도 이 지역의 자랑입니다
아름다운 강과 바다, 소박한 지역 먹거리를 함께 경험할 수 있습니다'
where BA_R_NO = 36;

update BIG_AREA
set BA_INFO = '가가와는 일본에서 가장 작은 면적을 가진 현으로 세토내해의 아름다운 섬과 사누키 우동으로 유명한 지역입니다
다카마쓰의 리쓰린 공원에서는 일본식 정원의 아름다움을 감상할 수 있으며 나오시마와 쇼도시마 등 예술과 자연이 어우러진 섬 여행도 인기가 많습니다
섬마다 독특한 분위기와 풍경을 가지고 있어 여유로운 여행을 즐기기에 좋습니다'
where BA_R_NO = 37;

update BIG_AREA
set BA_INFO = '에히메는 시코쿠 북서부에 위치한 지역으로 따뜻한 기후와 아름다운 바다, 전통 온천으로 유명합니다
일본에서 가장 오래된 온천 중 하나로 알려진 도고 온천과 역사적인 마쓰야마성이 대표적인 관광명소입니다
감귤과 귤 주스 등 다양한 과일이 유명하며 시마나미카이도에서는 바다와 섬을 연결하는 아름다운 자전거 여행을 즐길 수 있습니다'
where BA_R_NO = 38;

update BIG_AREA
set BA_INFO = '고치는 태평양과 맞닿은 시코쿠 남부의 지역으로 웅장한 자연과 여유로운 해안 풍경이 매력적입니다
맑은 물로 유명한 시만토강과 신비로운 다카치호가 아닌 니요도강의 청류, 가쓰라하마 해변 등 아름다운 자연 명소가 많습니다
가다랑어 타타키와 신선한 해산물, 활기찬 히로메 시장 등 지역 특유의 먹거리 문화도 유명합니다'
where BA_R_NO = 39;

update BIG_AREA
set BA_INFO = '후쿠오카는 규슈의 중심 도시로 편리한 교통과 활기찬 도시 분위기, 풍부한 먹거리로 유명한 일본 대표 여행지입니다
하카타와 텐진에서는 쇼핑과 미식을 즐길 수 있으며 다자이후 텐만구와 오호리 공원 등 여유롭게 둘러보기 좋은 관광명소도 많습니다
하카타 라멘과 모츠나베, 명란젓 등 개성 있는 음식과 야타이 포장마차 문화가 특히 매력적입니다'
where BA_R_NO = 40;

update BIG_AREA
set BA_INFO = '사가는 규슈 북서부에 위치한 지역으로 전통 공예와 아름다운 자연, 온천을 함께 즐길 수 있는 곳입니다
아리타와 이마리 지역은 일본을 대표하는 도자기 산지로 유명하며 가라쓰성 주변의 해안 풍경과 다케오 온천, 우레시노 온천도 인기 관광지입니다
사가규와 신선한 해산물 등 지역 특산 먹거리도 풍부합니다'
where BA_R_NO = 41;

update BIG_AREA
set BA_INFO = '나가사키는 오랜 국제교류의 역사를 간직한 항구 도시로 일본과 서양 문화가 독특하게 어우러진 지역입니다
글로버 가든과 오우라 천주당, 데지마 등 이국적인 분위기의 역사 명소가 많으며 이나사야마 전망대에서는 아름다운 야경을 감상할 수 있습니다
나가사키 짬뽕과 카스텔라 등 독특한 향토 음식도 여행의 즐거움을 더해줍니다'
where BA_R_NO = 42;

update BIG_AREA
set BA_INFO = '구마모토는 규슈 중앙부에 위치한 지역으로 웅장한 역사 유적과 아름다운 자연경관을 함께 즐길 수 있습니다
일본의 대표적인 성곽인 구마모토성과 세계적으로 유명한 아소산의 광활한 초원과 분화구가 주요 관광명소입니다
구로카와 온천과 아소 지역의 목장 풍경, 말고기 요리와 구마모토 라멘 등 다양한 매력을 경험할 수 있습니다'
where BA_R_NO = 43;

update BIG_AREA
set BA_INFO = '오이타는 일본을 대표하는 온천 관광지로 풍부한 온천 자원과 아름다운 자연환경을 자랑하는 지역입니다
벳푸에서는 다양한 형태의 온천과 지옥온천 순례를 즐길 수 있으며 유후인에서는 한적한 거리와 긴린코 호수의 아름다운 풍경을 만날 수 있습니다
온천을 중심으로 휴식과 미식을 함께 즐기기에 좋은 여행지입니다'
where BA_R_NO = 44;

update BIG_AREA
set BA_INFO = '미야자키는 규슈 남동부에 위치한 지역으로 따뜻한 기후와 푸른 바다, 아열대 식생이 어우러진 남국의 분위기가 특징입니다
아오시마 신사와 니치난 해안의 아름다운 풍경, 신비로운 자연경관을 자랑하는 다카치호 협곡이 대표적인 관광명소입니다
미야자키규와 망고, 치킨 난반 등 지역 특산 음식도 유명합니다'
where BA_R_NO = 45;

update BIG_AREA
set BA_INFO = '가고시마는 규슈 남쪽에 위치한 지역으로 활화산과 푸른 바다, 따뜻한 남국의 자연을 경험할 수 있는 곳입니다
도시 앞바다에 자리한 사쿠라지마 화산은 가고시마를 상징하는 명소이며 이부스키의 모래찜질 온천과 야쿠시마의 원시림도 유명합니다
흑돼지 요리와 고구마 소주 등 독특한 지역 먹거리와 함께 특별한 여행을 즐길 수 있습니다'
where BA_R_NO = 46;

update BIG_AREA
set BA_INFO = '오키나와는 일본 최남단에 위치한 섬 지역으로 에메랄드빛 바다와 아름다운 산호초, 독특한 류큐 왕국의 문화가 특징입니다
슈리성과 국제거리에서는 오키나와의 역사와 문화를 경험할 수 있으며 츄라우미 수족관과 이시가키섬, 미야코섬 등에서는 아름다운 바다와 해양 액티비티를 즐길 수 있습니다
오키나와 소바와 고야참푸루 등 독특한 향토 음식까지 더해져 일본 본토와는 또 다른 매력을 느낄 수 있습니다'
where BA_R_NO = 47;


select * from BIG_AREA;
