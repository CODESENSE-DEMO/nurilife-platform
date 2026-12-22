package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbOutCallDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbOutCallDaySumDAO.java
 * @Description : 아웃바운드콜 일집계에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     강민호         최초생성
 * @ 2015.05.14     권혁진         CSR-2015-0709 차세대 전환 대응
 * @ 2020.10.06     최동욱         CSR-2020-0844 운영 오류 수정
 * @ 2022.05.12     박지영         CSR-2022-0127 예외처리 보완
 * @ 2022.09.21     신미경         CSR-2022-0878 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbOutCallDaySumDAO")
public class CbOutCallDaySumDAO extends EgovAbstractMapper {

	/**
	 * 아웃바운드콜 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbOutCallDaySumVO
	 * @exception Exception
	 */
	public void insertCbOutCallDaySum(CbOutCallDaySumVO vo) throws Exception {
		insert("cbOutCallDaySumDAO.insertCbOutCallDaySum", vo);
	}

	/**
	 * 아웃바운드콜 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbOutCallDaySumVO
	 * @exception Exception
	 */
	public void updateCbOutCallDaySum(CbOutCallDaySumVO vo) throws Exception {
		update("cbOutCallDaySumDAO.updateCbOutCallDaySum", vo);
	}

	/**
	 * 아웃바운드콜 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbOutCallDaySumVO
	 * @exception Exception
	 */
	public void deleteCbOutCallDaySum(CbOutCallDaySumVO vo) throws Exception {
		delete("cbOutCallDaySumDAO.deleteCbOutCallDaySum", vo);
	}

	/**
	 * 아웃바운드콜 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallDaySumVO
	 * @return 조회한 아웃바운드콜 일집계
	 * @exception Exception
	 */
	public CbOutCallDaySumVO selectCbOutCallDaySum(CbOutCallDaySumVO vo) throws Exception {
		return (CbOutCallDaySumVO) selectOne("cbOutCallDaySumDAO.selectCbOutCallDaySum", vo);
	}

	/**
	 * 아웃바운드콜 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 일집계 목록
	 * @exception Exception
	 */
	public List<?> selectCbOutCallDaySumList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbOutCallDaySumDAO.selectCbOutCallDaySumList", searchVO);
	}

	/**
	 * 아웃바운드콜 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 일집계 총 갯수
	 * @exception
	 */
	public int selectCbOutCallDaySumListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbOutCallDaySumDAO.selectCbOutCallDaySumListTotCnt", searchVO);
	}

}
