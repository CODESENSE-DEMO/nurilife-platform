package kr.co.nurilife.fis.iv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvBondMonClsService.java
 * @Description : 채권투자 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     서준호         최초생성
 * @ 2015.04.11     강민호         CSR-2015-0049 운영 오류 수정
 * @ 2017.01.06     조은비         CSR-2017-0068 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface IvBondMonClsService {

	/**
	 * 채권투자 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvBondMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertIvBondMonCls(IvBondMonClsVO vo) throws Exception;

	/**
	 * 채권투자 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvBondMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void updateIvBondMonCls(IvBondMonClsVO vo) throws Exception;

	/**
	 * 채권투자 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvBondMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteIvBondMonCls(IvBondMonClsVO vo) throws Exception;

	/**
	 * 채권투자 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondMonClsVO
	 * @return 조회한 채권투자 월마감
	 * @exception Exception
	 */
	IvBondMonClsVO selectIvBondMonCls(IvBondMonClsVO vo) throws Exception;

	/**
	 * 채권투자 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 월마감 목록
	 * @exception Exception
	 */
	List<?> selectIvBondMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 채권투자 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 월마감 총 갯수
	 * @exception
	 */
	int selectIvBondMonClsListTotCnt(CmmDefaultVO searchVO);

}
