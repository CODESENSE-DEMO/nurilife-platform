package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.mb.service.MbDeviceTrgtVO;
import kr.co.nurilife.cpt.mb.service.MbDeviceVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbDeviceProcMapper.java
 * @Description : 등록기기 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     임재현         최초생성
 * @ 2019.05.08     최동욱         CSR-2019-0328 페이징 오류 수정
 * @ 2021.02.05     오지은         CSR-2021-0162 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbDeviceProcMapper")
public interface MbDeviceProcMapper {

	/** 처리할 행을 잠그고 조회 */
	MbDeviceVO selectForUpdate(String deviceNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<MbDeviceVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<MbDeviceVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String deviceNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String deviceNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String deviceNo) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<MbDeviceTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String deviceNo) throws Exception;
}
