package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MyContInfoChgHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MyContInfoChgHistMapper.java
 * @Description : 계약정보변경 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     최동욱         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("myContInfoChgHistMapper")
public interface MyContInfoChgHistMapper {

	/** 계약정보변경 변경이력 등록 */
	void registMyContInfoChgHist(MyContInfoChgHistVO vo) throws Exception;

	/** 계약정보변경 변경이력 수정 */
	void modifyMyContInfoChgHist(MyContInfoChgHistVO vo) throws Exception;

	/** 계약정보변경 변경이력 삭제 */
	void removeMyContInfoChgHist(MyContInfoChgHistVO vo) throws Exception;

	/** 계약정보변경 변경이력 상세조회 */
	MyContInfoChgHistVO retrieveMyContInfoChgHist(MyContInfoChgHistVO vo) throws Exception;

	/** 계약정보변경 변경이력 목록조회 */
	List<?> retrieveMyContInfoChgHistList(CmmDefaultVO searchVO) throws Exception;

	/** 계약정보변경 변경이력 목록 건수 */
	int retrieveMyContInfoChgHistListCnt(CmmDefaultVO searchVO);

}
