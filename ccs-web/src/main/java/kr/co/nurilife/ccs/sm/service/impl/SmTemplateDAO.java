package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmTemplateVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmTemplateDAO.java
 * @Description : 메시지템플릿에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     이정민         최초생성
 * @ 2021.02.17     임재현         CSR-2021-0464 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smTemplateDAO")
public class SmTemplateDAO extends EgovAbstractMapper {

	/**
	 * 메시지템플릿을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateVO
	 * @exception Exception
	 */
	public void insertSmTemplate(SmTemplateVO vo) throws Exception {
		insert("smTemplateDAO.insertSmTemplate", vo);
	}

	/**
	 * 메시지템플릿을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateVO
	 * @exception Exception
	 */
	public void updateSmTemplate(SmTemplateVO vo) throws Exception {
		update("smTemplateDAO.updateSmTemplate", vo);
	}

	/**
	 * 메시지템플릿을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateVO
	 * @exception Exception
	 */
	public void deleteSmTemplate(SmTemplateVO vo) throws Exception {
		delete("smTemplateDAO.deleteSmTemplate", vo);
	}

	/**
	 * 메시지템플릿을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateVO
	 * @return 조회한 메시지템플릿
	 * @exception Exception
	 */
	public SmTemplateVO selectSmTemplate(SmTemplateVO vo) throws Exception {
		return (SmTemplateVO) selectOne("smTemplateDAO.selectSmTemplate", vo);
	}

	/**
	 * 메시지템플릿 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 목록
	 * @exception Exception
	 */
	public List<?> selectSmTemplateList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smTemplateDAO.selectSmTemplateList", searchVO);
	}

	/**
	 * 메시지템플릿 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 총 갯수
	 * @exception
	 */
	public int selectSmTemplateListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smTemplateDAO.selectSmTemplateListTotCnt", searchVO);
	}

}
