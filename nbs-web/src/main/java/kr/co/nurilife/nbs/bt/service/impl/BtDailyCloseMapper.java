package kr.co.nurilife.nbs.bt.service.impl;

import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BtDailyCloseMapper.java
 * @Description : 일마감 배치 Mapper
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
@Mapper("btDailyCloseMapper")
public interface BtDailyCloseMapper {

	long insertJobStart(String jobId) throws Exception;

	void updateJobEnd(Map<String, Object> param) throws Exception;

	List<Map<String, Object>> selectAutoJudgeTarget(String baseDt) throws Exception;

	int updateHoldExpired(String baseDt) throws Exception;

	int selectDailyContCnt(String baseDt) throws Exception;

	int selectDailyIssuedCnt(String baseDt) throws Exception;
}
