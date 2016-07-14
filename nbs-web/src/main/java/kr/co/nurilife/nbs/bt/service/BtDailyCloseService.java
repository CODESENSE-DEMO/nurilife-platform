package kr.co.nurilife.nbs.bt.service;

import java.util.Map;

/**
 * @Class Name : BtDailyCloseService.java
 * @Description : 일마감 배치 Service
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.07.04     권혁진        최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2016.07.04
 * @version 1.0
 */
public interface BtDailyCloseService {

	Map<String, Object> runDailyClose(String baseDt) throws Exception;
}
