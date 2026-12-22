package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvLoanErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvLoanErrDAO.java
 * @Description : 대출자산 오류에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     황보람         최초생성
 * @ 2013.09.01     한승우         CSR-2013-0294 검색조건 기본값 변경
 * @ 2015.09.14     김성훈         CSR-2015-0370 불필요 로그 정리
 * @ 2023.04.02     윤태식         CSR-2023-0706 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivLoanErrDAO")
public class IvLoanErrDAO extends EgovAbstractMapper {

	/**
	 * 대출자산 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvLoanErrVO
	 * @exception Exception
	 */
	public void insertIvLoanErr(IvLoanErrVO vo) throws Exception {
		insert("ivLoanErrDAO.insertIvLoanErr", vo);
	}

	/**
	 * 대출자산 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvLoanErrVO
	 * @exception Exception
	 */
	public void updateIvLoanErr(IvLoanErrVO vo) throws Exception {
		update("ivLoanErrDAO.updateIvLoanErr", vo);
	}

	/**
	 * 대출자산 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvLoanErrVO
	 * @exception Exception
	 */
	public void deleteIvLoanErr(IvLoanErrVO vo) throws Exception {
		delete("ivLoanErrDAO.deleteIvLoanErr", vo);
	}

	/**
	 * 대출자산 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanErrVO
	 * @return 조회한 대출자산 오류
	 * @exception Exception
	 */
	public IvLoanErrVO selectIvLoanErr(IvLoanErrVO vo) throws Exception {
		return (IvLoanErrVO) selectOne("ivLoanErrDAO.selectIvLoanErr", vo);
	}

	/**
	 * 대출자산 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 오류 목록
	 * @exception Exception
	 */
	public List<?> selectIvLoanErrList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivLoanErrDAO.selectIvLoanErrList", searchVO);
	}

	/**
	 * 대출자산 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 오류 총 갯수
	 * @exception
	 */
	public int selectIvLoanErrListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivLoanErrDAO.selectIvLoanErrListTotCnt", searchVO);
	}

}
