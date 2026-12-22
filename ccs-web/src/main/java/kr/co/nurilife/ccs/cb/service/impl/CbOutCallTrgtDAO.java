package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbOutCallTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbOutCallTrgtDAO.java
 * @Description : 아웃바운드콜 처리대상에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     김성훈         최초생성
 * @ 2017.07.05     장혜린         CSR-2017-0553 컬럼 추가에 따른 수정
 * @ 2019.05.08     윤태식         CSR-2019-0652 성능 개선(인덱스 힌트 추가)
 * @ 2021.02.01     권혁진         CSR-2021-0723 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbOutCallTrgtDAO")
public class CbOutCallTrgtDAO extends EgovAbstractMapper {

	/**
	 * 아웃바운드콜 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbOutCallTrgtVO
	 * @exception Exception
	 */
	public void insertCbOutCallTrgt(CbOutCallTrgtVO vo) throws Exception {
		insert("cbOutCallTrgtDAO.insertCbOutCallTrgt", vo);
	}

	/**
	 * 아웃바운드콜 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbOutCallTrgtVO
	 * @exception Exception
	 */
	public void updateCbOutCallTrgt(CbOutCallTrgtVO vo) throws Exception {
		update("cbOutCallTrgtDAO.updateCbOutCallTrgt", vo);
	}

	/**
	 * 아웃바운드콜 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbOutCallTrgtVO
	 * @exception Exception
	 */
	public void deleteCbOutCallTrgt(CbOutCallTrgtVO vo) throws Exception {
		delete("cbOutCallTrgtDAO.deleteCbOutCallTrgt", vo);
	}

	/**
	 * 아웃바운드콜 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallTrgtVO
	 * @return 조회한 아웃바운드콜 처리대상
	 * @exception Exception
	 */
	public CbOutCallTrgtVO selectCbOutCallTrgt(CbOutCallTrgtVO vo) throws Exception {
		return (CbOutCallTrgtVO) selectOne("cbOutCallTrgtDAO.selectCbOutCallTrgt", vo);
	}

	/**
	 * 아웃바운드콜 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 처리대상 목록
	 * @exception Exception
	 */
	public List<?> selectCbOutCallTrgtList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbOutCallTrgtDAO.selectCbOutCallTrgtList", searchVO);
	}

	/**
	 * 아웃바운드콜 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 처리대상 총 갯수
	 * @exception
	 */
	public int selectCbOutCallTrgtListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbOutCallTrgtDAO.selectCbOutCallTrgtListTotCnt", searchVO);
	}

}
