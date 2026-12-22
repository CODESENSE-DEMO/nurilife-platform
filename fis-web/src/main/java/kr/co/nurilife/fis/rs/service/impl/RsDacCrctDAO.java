package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import kr.co.nurilife.fis.rs.service.RsDacCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : RsDacCrctDAO.java
 * @Description : 이연신계약비 정정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     박지영         최초생성
 * @ 2016.04.24     신미경         CSR-2016-0698 조회조건 추가
 * @ 2023.12.01     이정민         CSR-2023-0446 조회조건 추가
 * @ 2024.10.09     윤태식         CSR-2024-0041 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("rsDacCrctDAO")
public class RsDacCrctDAO extends EgovAbstractMapper {

	/**
	 * 이연신계약비 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsDacCrctVO
	 * @exception Exception
	 */
	public void insertRsDacCrct(RsDacCrctVO vo) throws Exception {
		insert("rsDacCrctDAO.insertRsDacCrct", vo);
	}

	/**
	 * 이연신계약비 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsDacCrctVO
	 * @exception Exception
	 */
	public void updateRsDacCrct(RsDacCrctVO vo) throws Exception {
		update("rsDacCrctDAO.updateRsDacCrct", vo);
	}

	/**
	 * 이연신계약비 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsDacCrctVO
	 * @exception Exception
	 */
	public void deleteRsDacCrct(RsDacCrctVO vo) throws Exception {
		delete("rsDacCrctDAO.deleteRsDacCrct", vo);
	}

	/**
	 * 이연신계약비 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacCrctVO
	 * @return 조회한 이연신계약비 정정
	 * @exception Exception
	 */
	public RsDacCrctVO selectRsDacCrct(RsDacCrctVO vo) throws Exception {
		return (RsDacCrctVO) selectOne("rsDacCrctDAO.selectRsDacCrct", vo);
	}

	/**
	 * 이연신계약비 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 정정 목록
	 * @exception Exception
	 */
	public List<?> selectRsDacCrctList(CmmDefaultVO searchVO) throws Exception {
		return selectList("rsDacCrctDAO.selectRsDacCrctList", searchVO);
	}

	/**
	 * 이연신계약비 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 정정 총 갯수
	 * @exception
	 */
	public int selectRsDacCrctListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("rsDacCrctDAO.selectRsDacCrctListTotCnt", searchVO);
	}

}
