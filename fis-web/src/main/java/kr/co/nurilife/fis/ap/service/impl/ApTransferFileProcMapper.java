package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.ap.service.ApTransferFileVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ApTransferFileProcMapper.java
 * @Description : 이체파일 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.27     이정민         최초생성
 * @ 2016.11.24     오지은         CSR-2016-0254 정렬순서 변경
 * @ 2017.07.27     이정민         CSR-2017-0654 운영 오류 수정
 * @ 2022.10.28     김성훈         CSR-2022-0711 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("apTransferFileProcMapper")
public interface ApTransferFileProcMapper {

	/** 처리할 행을 잠그고 조회 */
	ApTransferFileVO selectForUpdate(String transferNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<ApTransferFileVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<ApTransferFileVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String transferNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String transferNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String transferNo) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String transferNo) throws Exception;
}
