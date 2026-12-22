package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import kr.co.nurilife.fis.rs.service.RsDacVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : RsDacDAO.java
 * @Description : 이연신계약비에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     윤태식         최초생성
 * @ 2014.05.12     황보람         CSR-2014-0807 조회조건 추가
 * @ 2014.06.12     권혁진         CSR-2014-0423 예외처리 보완
 * @ 2021.11.24     오지은         CSR-2021-0100 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("rsDacDAO")
public class RsDacDAO extends EgovAbstractMapper {

	/**
	 * 이연신계약비을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsDacVO
	 * @exception Exception
	 */
	public void insertRsDac(RsDacVO vo) throws Exception {
		insert("rsDacDAO.insertRsDac", vo);
	}

	/**
	 * 이연신계약비을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsDacVO
	 * @exception Exception
	 */
	public void updateRsDac(RsDacVO vo) throws Exception {
		update("rsDacDAO.updateRsDac", vo);
	}

	/**
	 * 이연신계약비을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsDacVO
	 * @exception Exception
	 */
	public void deleteRsDac(RsDacVO vo) throws Exception {
		delete("rsDacDAO.deleteRsDac", vo);
	}

	/**
	 * 이연신계약비을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacVO
	 * @return 조회한 이연신계약비
	 * @exception Exception
	 */
	public RsDacVO selectRsDac(RsDacVO vo) throws Exception {
		return (RsDacVO) selectOne("rsDacDAO.selectRsDac", vo);
	}

	/**
	 * 이연신계약비 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 목록
	 * @exception Exception
	 */
	public List<?> selectRsDacList(CmmDefaultVO searchVO) throws Exception {
		return selectList("rsDacDAO.selectRsDacList", searchVO);
	}

	/**
	 * 이연신계약비 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 총 갯수
	 * @exception
	 */
	public int selectRsDacListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("rsDacDAO.selectRsDacListTotCnt", searchVO);
	}

}
