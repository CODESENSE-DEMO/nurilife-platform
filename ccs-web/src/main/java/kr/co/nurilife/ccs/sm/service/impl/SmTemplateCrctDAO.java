package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmTemplateCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmTemplateCrctDAO.java
 * @Description : 메시지템플릿 정정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     김성훈         최초생성
 * @ 2016.08.22     오지은         CSR-2016-0711 신규 상품 대응
 * @ 2016.12.27     최동욱         CSR-2016-0203 예외처리 보완
 * @ 2019.11.13     김성훈         CSR-2019-0768 화면 항목 변경
 * @ 2020.04.08     박지영         CSR-2020-0374 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smTemplateCrctDAO")
public class SmTemplateCrctDAO extends EgovAbstractMapper {

	/**
	 * 메시지템플릿 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateCrctVO
	 * @exception Exception
	 */
	public void insertSmTemplateCrct(SmTemplateCrctVO vo) throws Exception {
		insert("smTemplateCrctDAO.insertSmTemplateCrct", vo);
	}

	/**
	 * 메시지템플릿 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateCrctVO
	 * @exception Exception
	 */
	public void updateSmTemplateCrct(SmTemplateCrctVO vo) throws Exception {
		update("smTemplateCrctDAO.updateSmTemplateCrct", vo);
	}

	/**
	 * 메시지템플릿 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateCrctVO
	 * @exception Exception
	 */
	public void deleteSmTemplateCrct(SmTemplateCrctVO vo) throws Exception {
		delete("smTemplateCrctDAO.deleteSmTemplateCrct", vo);
	}

	/**
	 * 메시지템플릿 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateCrctVO
	 * @return 조회한 메시지템플릿 정정
	 * @exception Exception
	 */
	public SmTemplateCrctVO selectSmTemplateCrct(SmTemplateCrctVO vo) throws Exception {
		return (SmTemplateCrctVO) selectOne("smTemplateCrctDAO.selectSmTemplateCrct", vo);
	}

	/**
	 * 메시지템플릿 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 정정 목록
	 * @exception Exception
	 */
	public List<?> selectSmTemplateCrctList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smTemplateCrctDAO.selectSmTemplateCrctList", searchVO);
	}

	/**
	 * 메시지템플릿 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 정정 총 갯수
	 * @exception
	 */
	public int selectSmTemplateCrctListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smTemplateCrctDAO.selectSmTemplateCrctListTotCnt", searchVO);
	}

}
