package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpRegulatoryHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpRegulatoryHistMapper.java
 * @Description : 감독보고 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     황보람         최초생성
 * @ 2018.03.08     조은비         CSR-2018-0352 성능 개선(인덱스 힌트 추가)
 * @ 2020.06.07     이정민         CSR-2020-0742 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpRegulatoryHistMapper")
public interface RpRegulatoryHistMapper {

	/** 감독보고 변경이력 등록 */
	void registRpRegulatoryHist(RpRegulatoryHistVO vo) throws Exception;

	/** 감독보고 변경이력 수정 */
	void modifyRpRegulatoryHist(RpRegulatoryHistVO vo) throws Exception;

	/** 감독보고 변경이력 삭제 */
	void removeRpRegulatoryHist(RpRegulatoryHistVO vo) throws Exception;

	/** 감독보고 변경이력 상세조회 */
	RpRegulatoryHistVO retrieveRpRegulatoryHist(RpRegulatoryHistVO vo) throws Exception;

	/** 감독보고 변경이력 목록조회 */
	List<?> retrieveRpRegulatoryHistList(CmmDefaultVO searchVO) throws Exception;

	/** 감독보고 변경이력 목록 건수 */
	int retrieveRpRegulatoryHistListCnt(CmmDefaultVO searchVO);

}
