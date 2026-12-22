package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdBannerVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdBannerMapper.java
 * @Description : 배너 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     김성훈         최초생성
 * @ 2019.07.24     서준호         CSR-2019-0447 권한 체크 추가
 * @ 2020.02.10     한승우         CSR-2020-0617 검색조건 기본값 변경
 * @ 2021.03.06     윤태식         CSR-2021-0539 컬럼 추가에 따른 수정
 * @ 2022.03.03     황보람         CSR-2022-0077 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdBannerMapper")
public interface BdBannerMapper {

	/** 배너 등록 */
	void registBdBanner(BdBannerVO vo) throws Exception;

	/** 배너 수정 */
	void modifyBdBanner(BdBannerVO vo) throws Exception;

	/** 배너 삭제 */
	void removeBdBanner(BdBannerVO vo) throws Exception;

	/** 배너 상세조회 */
	BdBannerVO retrieveBdBanner(BdBannerVO vo) throws Exception;

	/** 배너 목록조회 */
	List<?> retrieveBdBannerList(CmmDefaultVO searchVO) throws Exception;

	/** 배너 목록 건수 */
	int retrieveBdBannerListCnt(CmmDefaultVO searchVO);

}
