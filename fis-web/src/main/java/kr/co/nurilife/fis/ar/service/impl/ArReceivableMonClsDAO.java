package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ar.service.ArReceivableMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ArReceivableMonClsDAO.java
 * @Description : 미수채권 월마감에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     정수진         최초생성
 * @ 2021.05.07     최동욱         CSR-2021-0587 금감원 지적사항 반영
 * @ 2021.11.15     황보람         CSR-2021-0465 운영 오류 수정
 * @ 2022.11.23     최동욱         CSR-2022-0083 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("arReceivableMonClsDAO")
public class ArReceivableMonClsDAO extends EgovAbstractMapper {

	/**
	 * 미수채권 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArReceivableMonClsVO
	 * @exception Exception
	 */
	public void insertArReceivableMonCls(ArReceivableMonClsVO vo) throws Exception {
		insert("arReceivableMonClsDAO.insertArReceivableMonCls", vo);
	}

	/**
	 * 미수채권 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArReceivableMonClsVO
	 * @exception Exception
	 */
	public void updateArReceivableMonCls(ArReceivableMonClsVO vo) throws Exception {
		update("arReceivableMonClsDAO.updateArReceivableMonCls", vo);
	}

	/**
	 * 미수채권 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArReceivableMonClsVO
	 * @exception Exception
	 */
	public void deleteArReceivableMonCls(ArReceivableMonClsVO vo) throws Exception {
		delete("arReceivableMonClsDAO.deleteArReceivableMonCls", vo);
	}

	/**
	 * 미수채권 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableMonClsVO
	 * @return 조회한 미수채권 월마감
	 * @exception Exception
	 */
	public ArReceivableMonClsVO selectArReceivableMonCls(ArReceivableMonClsVO vo) throws Exception {
		return (ArReceivableMonClsVO) selectOne("arReceivableMonClsDAO.selectArReceivableMonCls", vo);
	}

	/**
	 * 미수채권 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 월마감 목록
	 * @exception Exception
	 */
	public List<?> selectArReceivableMonClsList(CmmDefaultVO searchVO) throws Exception {
		return selectList("arReceivableMonClsDAO.selectArReceivableMonClsList", searchVO);
	}

	/**
	 * 미수채권 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 월마감 총 갯수
	 * @exception
	 */
	public int selectArReceivableMonClsListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("arReceivableMonClsDAO.selectArReceivableMonClsListTotCnt", searchVO);
	}

}
