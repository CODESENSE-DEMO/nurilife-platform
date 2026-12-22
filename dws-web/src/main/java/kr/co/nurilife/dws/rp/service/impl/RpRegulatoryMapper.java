package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpRegulatoryVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpRegulatoryMapper.java
 * @Description : 감독보고 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     박지영         최초생성
 * @ 2018.04.28     박지영         CSR-2018-0340 정렬순서 변경
 * @ 2022.02.27     오지은         CSR-2022-0269 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpRegulatoryMapper")
public interface RpRegulatoryMapper {

	/** 감독보고 등록 */
	void registRpRegulatory(RpRegulatoryVO vo) throws Exception;

	/** 감독보고 수정 */
	void modifyRpRegulatory(RpRegulatoryVO vo) throws Exception;

	/** 감독보고 삭제 */
	void removeRpRegulatory(RpRegulatoryVO vo) throws Exception;

	/** 감독보고 상세조회 */
	RpRegulatoryVO retrieveRpRegulatory(RpRegulatoryVO vo) throws Exception;

	/** 감독보고 목록조회 */
	List<?> retrieveRpRegulatoryList(CmmDefaultVO searchVO) throws Exception;

	/** 감독보고 목록 건수 */
	int retrieveRpRegulatoryListCnt(CmmDefaultVO searchVO);

}
