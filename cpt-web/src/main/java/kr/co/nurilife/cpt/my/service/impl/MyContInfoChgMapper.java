package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MyContInfoChgVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MyContInfoChgMapper.java
 * @Description : 계약정보변경 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     최동욱         최초생성
 * @ 2021.12.25     강민호         CSR-2021-0371 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("myContInfoChgMapper")
public interface MyContInfoChgMapper {

	/** 계약정보변경 등록 */
	void registMyContInfoChg(MyContInfoChgVO vo) throws Exception;

	/** 계약정보변경 수정 */
	void modifyMyContInfoChg(MyContInfoChgVO vo) throws Exception;

	/** 계약정보변경 삭제 */
	void removeMyContInfoChg(MyContInfoChgVO vo) throws Exception;

	/** 계약정보변경 상세조회 */
	MyContInfoChgVO retrieveMyContInfoChg(MyContInfoChgVO vo) throws Exception;

	/** 계약정보변경 목록조회 */
	List<?> retrieveMyContInfoChgList(CmmDefaultVO searchVO) throws Exception;

	/** 계약정보변경 목록 건수 */
	int retrieveMyContInfoChgListCnt(CmmDefaultVO searchVO);

}
