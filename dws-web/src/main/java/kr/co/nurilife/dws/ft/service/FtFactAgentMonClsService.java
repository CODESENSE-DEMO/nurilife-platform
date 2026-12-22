package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactAgentMonClsService.java
 * @Description : 설계사실적팩트 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     최동욱         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactAgentMonClsService {

	/**
	 * 설계사실적팩트 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactAgentMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactAgentMonCls(FtFactAgentMonClsVO vo) throws Exception;

	/**
	 * 설계사실적팩트 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactAgentMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactAgentMonCls(FtFactAgentMonClsVO vo) throws Exception;

	/**
	 * 설계사실적팩트 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactAgentMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactAgentMonCls(FtFactAgentMonClsVO vo) throws Exception;

	/**
	 * 설계사실적팩트 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactAgentMonClsVO
	 * @return 조회한 설계사실적팩트 월마감
	 * @exception Exception
	 */
	FtFactAgentMonClsVO retrieveFtFactAgentMonCls(FtFactAgentMonClsVO vo) throws Exception;

	/**
	 * 설계사실적팩트 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 월마감 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactAgentMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 설계사실적팩트 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 월마감 총 갯수
	 * @exception
	 */
	int retrieveFtFactAgentMonClsListCnt(CmmDefaultVO searchVO);

}
