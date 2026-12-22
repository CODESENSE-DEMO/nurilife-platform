package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvLoanMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvLoanMonClsDAO.java
 * @Description : 대출자산 월마감에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.02     권혁진         최초생성
 * @ 2018.02.10     조은비         CSR-2018-0028 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivLoanMonClsDAO")
public class IvLoanMonClsDAO extends EgovAbstractMapper {

	/**
	 * 대출자산 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvLoanMonClsVO
	 * @exception Exception
	 */
	public void insertIvLoanMonCls(IvLoanMonClsVO vo) throws Exception {
		insert("ivLoanMonClsDAO.insertIvLoanMonCls", vo);
	}

	/**
	 * 대출자산 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvLoanMonClsVO
	 * @exception Exception
	 */
	public void updateIvLoanMonCls(IvLoanMonClsVO vo) throws Exception {
		update("ivLoanMonClsDAO.updateIvLoanMonCls", vo);
	}

	/**
	 * 대출자산 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvLoanMonClsVO
	 * @exception Exception
	 */
	public void deleteIvLoanMonCls(IvLoanMonClsVO vo) throws Exception {
		delete("ivLoanMonClsDAO.deleteIvLoanMonCls", vo);
	}

	/**
	 * 대출자산 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanMonClsVO
	 * @return 조회한 대출자산 월마감
	 * @exception Exception
	 */
	public IvLoanMonClsVO selectIvLoanMonCls(IvLoanMonClsVO vo) throws Exception {
		return (IvLoanMonClsVO) selectOne("ivLoanMonClsDAO.selectIvLoanMonCls", vo);
	}

	/**
	 * 대출자산 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 월마감 목록
	 * @exception Exception
	 */
	public List<?> selectIvLoanMonClsList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivLoanMonClsDAO.selectIvLoanMonClsList", searchVO);
	}

	/**
	 * 대출자산 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 월마감 총 갯수
	 * @exception
	 */
	public int selectIvLoanMonClsListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivLoanMonClsDAO.selectIvLoanMonClsListTotCnt", searchVO);
	}

}
