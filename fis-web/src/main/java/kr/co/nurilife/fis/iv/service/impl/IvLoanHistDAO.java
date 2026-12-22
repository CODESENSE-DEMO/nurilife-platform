package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvLoanHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvLoanHistDAO.java
 * @Description : 대출자산 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     조은비         최초생성
 * @ 2016.03.06     한승우         CSR-2016-0677 컬럼 추가에 따른 수정
 * @ 2019.05.18     윤태식         CSR-2019-0592 예외처리 보완
 * @ 2024.01.27     김성훈         CSR-2024-0061 컬럼 추가에 따른 수정
 * @ 2024.07.24     김성훈         CSR-2024-0632 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivLoanHistDAO")
public class IvLoanHistDAO extends EgovAbstractMapper {

	/**
	 * 대출자산 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvLoanHistVO
	 * @exception Exception
	 */
	public void insertIvLoanHist(IvLoanHistVO vo) throws Exception {
		insert("ivLoanHistDAO.insertIvLoanHist", vo);
	}

	/**
	 * 대출자산 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvLoanHistVO
	 * @exception Exception
	 */
	public void updateIvLoanHist(IvLoanHistVO vo) throws Exception {
		update("ivLoanHistDAO.updateIvLoanHist", vo);
	}

	/**
	 * 대출자산 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvLoanHistVO
	 * @exception Exception
	 */
	public void deleteIvLoanHist(IvLoanHistVO vo) throws Exception {
		delete("ivLoanHistDAO.deleteIvLoanHist", vo);
	}

	/**
	 * 대출자산 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanHistVO
	 * @return 조회한 대출자산 변경이력
	 * @exception Exception
	 */
	public IvLoanHistVO selectIvLoanHist(IvLoanHistVO vo) throws Exception {
		return (IvLoanHistVO) selectOne("ivLoanHistDAO.selectIvLoanHist", vo);
	}

	/**
	 * 대출자산 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectIvLoanHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivLoanHistDAO.selectIvLoanHistList", searchVO);
	}

	/**
	 * 대출자산 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 변경이력 총 갯수
	 * @exception
	 */
	public int selectIvLoanHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivLoanHistDAO.selectIvLoanHistListTotCnt", searchVO);
	}

}
