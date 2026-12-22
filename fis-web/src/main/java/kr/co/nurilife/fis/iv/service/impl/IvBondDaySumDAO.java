package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvBondDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvBondDaySumDAO.java
 * @Description : 채권투자 일집계에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.27     김성훈         최초생성
 * @ 2013.05.27     한승우         CSR-2013-0248 성능 개선(인덱스 힌트 추가)
 * @ 2015.10.03     강민호         CSR-2015-0576 정렬순서 변경
 * @ 2020.12.16     한승우         CSR-2020-0646 불필요 로그 정리
 * @ 2024.05.22     서준호         CSR-2024-0513 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivBondDaySumDAO")
public class IvBondDaySumDAO extends EgovAbstractMapper {

	/**
	 * 채권투자 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvBondDaySumVO
	 * @exception Exception
	 */
	public void insertIvBondDaySum(IvBondDaySumVO vo) throws Exception {
		insert("ivBondDaySumDAO.insertIvBondDaySum", vo);
	}

	/**
	 * 채권투자 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvBondDaySumVO
	 * @exception Exception
	 */
	public void updateIvBondDaySum(IvBondDaySumVO vo) throws Exception {
		update("ivBondDaySumDAO.updateIvBondDaySum", vo);
	}

	/**
	 * 채권투자 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvBondDaySumVO
	 * @exception Exception
	 */
	public void deleteIvBondDaySum(IvBondDaySumVO vo) throws Exception {
		delete("ivBondDaySumDAO.deleteIvBondDaySum", vo);
	}

	/**
	 * 채권투자 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondDaySumVO
	 * @return 조회한 채권투자 일집계
	 * @exception Exception
	 */
	public IvBondDaySumVO selectIvBondDaySum(IvBondDaySumVO vo) throws Exception {
		return (IvBondDaySumVO) selectOne("ivBondDaySumDAO.selectIvBondDaySum", vo);
	}

	/**
	 * 채권투자 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 일집계 목록
	 * @exception Exception
	 */
	public List<?> selectIvBondDaySumList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivBondDaySumDAO.selectIvBondDaySumList", searchVO);
	}

	/**
	 * 채권투자 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 일집계 총 갯수
	 * @exception
	 */
	public int selectIvBondDaySumListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivBondDaySumDAO.selectIvBondDaySumListTotCnt", searchVO);
	}

}
