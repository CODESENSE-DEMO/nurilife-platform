package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdBannerAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdBannerAtchMapper.java
 * @Description : 배너 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     최동욱         최초생성
 * @ 2021.05.23     신미경         CSR-2021-0345 운영 오류 수정
 * @ 2022.03.18     장혜린         CSR-2022-0712 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdBannerAtchMapper")
public interface BdBannerAtchMapper {

	/** 배너 첨부 등록 */
	void registBdBannerAtch(BdBannerAtchVO vo) throws Exception;

	/** 배너 첨부 수정 */
	void modifyBdBannerAtch(BdBannerAtchVO vo) throws Exception;

	/** 배너 첨부 삭제 */
	void removeBdBannerAtch(BdBannerAtchVO vo) throws Exception;

	/** 배너 첨부 상세조회 */
	BdBannerAtchVO retrieveBdBannerAtch(BdBannerAtchVO vo) throws Exception;

	/** 배너 첨부 목록조회 */
	List<?> retrieveBdBannerAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 배너 첨부 목록 건수 */
	int retrieveBdBannerAtchListCnt(CmmDefaultVO searchVO);

}
