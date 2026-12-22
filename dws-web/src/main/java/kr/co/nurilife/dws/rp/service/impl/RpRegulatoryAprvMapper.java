package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpRegulatoryAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpRegulatoryAprvMapper.java
 * @Description : 감독보고 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     황보람         최초생성
 * @ 2019.09.09     오지은         CSR-2019-0032 권한 체크 추가
 * @ 2022.03.03     정수진         CSR-2022-0388 성능 개선(인덱스 힌트 추가)
 * @ 2023.03.12     황보람         CSR-2023-0446 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpRegulatoryAprvMapper")
public interface RpRegulatoryAprvMapper {

	/** 감독보고 결재 등록 */
	void registRpRegulatoryAprv(RpRegulatoryAprvVO vo) throws Exception;

	/** 감독보고 결재 수정 */
	void modifyRpRegulatoryAprv(RpRegulatoryAprvVO vo) throws Exception;

	/** 감독보고 결재 삭제 */
	void removeRpRegulatoryAprv(RpRegulatoryAprvVO vo) throws Exception;

	/** 감독보고 결재 상세조회 */
	RpRegulatoryAprvVO retrieveRpRegulatoryAprv(RpRegulatoryAprvVO vo) throws Exception;

	/** 감독보고 결재 목록조회 */
	List<?> retrieveRpRegulatoryAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 감독보고 결재 목록 건수 */
	int retrieveRpRegulatoryAprvListCnt(CmmDefaultVO searchVO);

}
