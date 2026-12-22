package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmRecruitNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmRecruitNotiMapper.java
 * @Description : 위촉 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     임재현         최초생성
 * @ 2018.01.18     조은비         CSR-2018-0516 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmRecruitNotiMapper")
public interface RmRecruitNotiMapper {

	/** 위촉 통지 등록 */
	void registRmRecruitNoti(RmRecruitNotiVO vo) throws Exception;

	/** 위촉 통지 수정 */
	void modifyRmRecruitNoti(RmRecruitNotiVO vo) throws Exception;

	/** 위촉 통지 삭제 */
	void removeRmRecruitNoti(RmRecruitNotiVO vo) throws Exception;

	/** 위촉 통지 상세조회 */
	RmRecruitNotiVO retrieveRmRecruitNoti(RmRecruitNotiVO vo) throws Exception;

	/** 위촉 통지 목록조회 */
	List<?> retrieveRmRecruitNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 위촉 통지 목록 건수 */
	int retrieveRmRecruitNotiListCnt(CmmDefaultVO searchVO);

}
