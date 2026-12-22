package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmTemplateCrctService;
import kr.co.nurilife.ccs.sm.service.SmTemplateCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SmTemplateCrctServiceImpl.java
 * @Description : 메시지템플릿 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.28     이정민         최초생성
 * @ 2017.01.09     정수진         CSR-2017-0342 조회조건 추가
 * @ 2024.08.21     김성훈         CSR-2024-0819 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smTemplateCrctService")
public class SmTemplateCrctServiceImpl extends EgovAbstractServiceImpl implements SmTemplateCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmTemplateCrctServiceImpl.class);

	/** SmTemplateCrctDAO */
	@Resource(name = "smTemplateCrctDAO")
	private SmTemplateCrctDAO smTemplateCrctDAO;

	/**
	 * 메시지템플릿 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmTemplateCrct(SmTemplateCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		smTemplateCrctDAO.insertSmTemplateCrct(vo);
		return vo.getTemplateNo();
	}

	/**
	 * 메시지템플릿 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmTemplateCrct(SmTemplateCrctVO vo) throws Exception {
		smTemplateCrctDAO.updateSmTemplateCrct(vo);
	}

	/**
	 * 메시지템플릿 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmTemplateCrct(SmTemplateCrctVO vo) throws Exception {
		smTemplateCrctDAO.deleteSmTemplateCrct(vo);
	}

	/**
	 * 메시지템플릿 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateCrctVO
	 * @return 조회한 메시지템플릿 정정
	 * @exception Exception
	 */
	@Override
	public SmTemplateCrctVO selectSmTemplateCrct(SmTemplateCrctVO vo) throws Exception {
		SmTemplateCrctVO resultVO = smTemplateCrctDAO.selectSmTemplateCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 메시지템플릿 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmTemplateCrctList(CmmDefaultVO searchVO) throws Exception {
		return smTemplateCrctDAO.selectSmTemplateCrctList(searchVO);
	}

	/**
	 * 메시지템플릿 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 정정 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmTemplateCrctListTotCnt(CmmDefaultVO searchVO) {
		return smTemplateCrctDAO.selectSmTemplateCrctListTotCnt(searchVO);
	}

}
