package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfAwardNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfAwardNotiMapper.java
 * @Description : 시상 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     강민호         최초생성
 * @ 2020.06.01     이정민         CSR-2020-0178 운영 오류 수정
 * @ 2022.11.06     오지은         CSR-2022-0147 금감원 지적사항 반영
 * @ 2024.02.12     신미경         CSR-2024-0159 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfAwardNotiMapper")
public interface PfAwardNotiMapper {

	/** 시상 통지 등록 */
	void registPfAwardNoti(PfAwardNotiVO vo) throws Exception;

	/** 시상 통지 수정 */
	void modifyPfAwardNoti(PfAwardNotiVO vo) throws Exception;

	/** 시상 통지 삭제 */
	void removePfAwardNoti(PfAwardNotiVO vo) throws Exception;

	/** 시상 통지 상세조회 */
	PfAwardNotiVO retrievePfAwardNoti(PfAwardNotiVO vo) throws Exception;

	/** 시상 통지 목록조회 */
	List<?> retrievePfAwardNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 시상 통지 목록 건수 */
	int retrievePfAwardNotiListCnt(CmmDefaultVO searchVO);

}
