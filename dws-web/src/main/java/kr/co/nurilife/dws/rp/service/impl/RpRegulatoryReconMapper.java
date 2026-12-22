package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpRegulatoryReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpRegulatoryReconMapper.java
 * @Description : 감독보고 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.03     임재현         최초생성
 * @ 2019.05.28     박지영         CSR-2019-0207 정렬순서 변경
 * @ 2020.06.26     강민호         CSR-2020-0333 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpRegulatoryReconMapper")
public interface RpRegulatoryReconMapper {

	/** 감독보고 대사 등록 */
	void registRpRegulatoryRecon(RpRegulatoryReconVO vo) throws Exception;

	/** 감독보고 대사 수정 */
	void modifyRpRegulatoryRecon(RpRegulatoryReconVO vo) throws Exception;

	/** 감독보고 대사 삭제 */
	void removeRpRegulatoryRecon(RpRegulatoryReconVO vo) throws Exception;

	/** 감독보고 대사 상세조회 */
	RpRegulatoryReconVO retrieveRpRegulatoryRecon(RpRegulatoryReconVO vo) throws Exception;

	/** 감독보고 대사 목록조회 */
	List<?> retrieveRpRegulatoryReconList(CmmDefaultVO searchVO) throws Exception;

	/** 감독보고 대사 목록 건수 */
	int retrieveRpRegulatoryReconListCnt(CmmDefaultVO searchVO);

}
