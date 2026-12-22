package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtScriptHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtScriptHistDAO.java
 * @Description : 상담스크립트 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     임재현         최초생성
 * @ 2020.04.25     최동욱         CSR-2020-0097 정렬순서 변경
 * @ 2022.01.18     한승우         CSR-2022-0820 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctScriptHistDAO")
public class CtScriptHistDAO extends EgovAbstractMapper {

	/**
	 * 상담스크립트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtScriptHistVO
	 * @exception Exception
	 */
	public void insertCtScriptHist(CtScriptHistVO vo) throws Exception {
		insert("ctScriptHistDAO.insertCtScriptHist", vo);
	}

	/**
	 * 상담스크립트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtScriptHistVO
	 * @exception Exception
	 */
	public void updateCtScriptHist(CtScriptHistVO vo) throws Exception {
		update("ctScriptHistDAO.updateCtScriptHist", vo);
	}

	/**
	 * 상담스크립트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtScriptHistVO
	 * @exception Exception
	 */
	public void deleteCtScriptHist(CtScriptHistVO vo) throws Exception {
		delete("ctScriptHistDAO.deleteCtScriptHist", vo);
	}

	/**
	 * 상담스크립트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptHistVO
	 * @return 조회한 상담스크립트 변경이력
	 * @exception Exception
	 */
	public CtScriptHistVO selectCtScriptHist(CtScriptHistVO vo) throws Exception {
		return (CtScriptHistVO) selectOne("ctScriptHistDAO.selectCtScriptHist", vo);
	}

	/**
	 * 상담스크립트 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectCtScriptHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctScriptHistDAO.selectCtScriptHistList", searchVO);
	}

	/**
	 * 상담스크립트 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 변경이력 총 갯수
	 * @exception
	 */
	public int selectCtScriptHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctScriptHistDAO.selectCtScriptHistListTotCnt", searchVO);
	}

}
