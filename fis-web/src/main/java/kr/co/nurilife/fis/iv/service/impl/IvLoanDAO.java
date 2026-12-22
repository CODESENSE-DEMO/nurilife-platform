package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvLoanVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvLoanDAO.java
 * @Description : 대출자산에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     이정민         최초생성
 * @ 2013.07.10     한승우         CSR-2013-0162 컬럼 추가에 따른 수정
 * @ 2016.05.16     임재현         CSR-2016-0199 불필요 로그 정리
 * @ 2017.09.16     박지영         CSR-2017-0055 권한 체크 추가
 * @ 2023.03.20     한승우         CSR-2023-0539 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivLoanDAO")
public class IvLoanDAO extends EgovAbstractMapper {

	/**
	 * 대출자산을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvLoanVO
	 * @exception Exception
	 */
	public void insertIvLoan(IvLoanVO vo) throws Exception {
		insert("ivLoanDAO.insertIvLoan", vo);
	}

	/**
	 * 대출자산을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvLoanVO
	 * @exception Exception
	 */
	public void updateIvLoan(IvLoanVO vo) throws Exception {
		update("ivLoanDAO.updateIvLoan", vo);
	}

	/**
	 * 대출자산을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvLoanVO
	 * @exception Exception
	 */
	public void deleteIvLoan(IvLoanVO vo) throws Exception {
		delete("ivLoanDAO.deleteIvLoan", vo);
	}

	/**
	 * 대출자산을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanVO
	 * @return 조회한 대출자산
	 * @exception Exception
	 */
	public IvLoanVO selectIvLoan(IvLoanVO vo) throws Exception {
		return (IvLoanVO) selectOne("ivLoanDAO.selectIvLoan", vo);
	}

	/**
	 * 대출자산 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 목록
	 * @exception Exception
	 */
	public List<?> selectIvLoanList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivLoanDAO.selectIvLoanList", searchVO);
	}

	/**
	 * 대출자산 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 총 갯수
	 * @exception
	 */
	public int selectIvLoanListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivLoanDAO.selectIvLoanListTotCnt", searchVO);
	}

}
