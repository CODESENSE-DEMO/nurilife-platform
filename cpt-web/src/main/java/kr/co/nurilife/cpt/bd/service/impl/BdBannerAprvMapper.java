package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdBannerAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdBannerAprvMapper.java
 * @Description : 배너 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     장혜린         최초생성
 * @ 2020.01.19     임재현         CSR-2020-0593 권한 체크 추가
 * @ 2021.06.01     한승우         CSR-2021-0378 조회조건 추가
 * @ 2023.12.03     장혜린         CSR-2023-0893 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdBannerAprvMapper")
public interface BdBannerAprvMapper {

	/** 배너 결재 등록 */
	void registBdBannerAprv(BdBannerAprvVO vo) throws Exception;

	/** 배너 결재 수정 */
	void modifyBdBannerAprv(BdBannerAprvVO vo) throws Exception;

	/** 배너 결재 삭제 */
	void removeBdBannerAprv(BdBannerAprvVO vo) throws Exception;

	/** 배너 결재 상세조회 */
	BdBannerAprvVO retrieveBdBannerAprv(BdBannerAprvVO vo) throws Exception;

	/** 배너 결재 목록조회 */
	List<?> retrieveBdBannerAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 배너 결재 목록 건수 */
	int retrieveBdBannerAprvListCnt(CmmDefaultVO searchVO);

}
