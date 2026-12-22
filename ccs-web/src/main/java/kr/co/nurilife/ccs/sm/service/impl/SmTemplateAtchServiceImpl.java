package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmTemplateAtchService;
import kr.co.nurilife.ccs.sm.service.SmTemplateAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SmTemplateAtchServiceImpl.java
 * @Description : 메시지템플릿 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     윤태식         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smTemplateAtchService")
public class SmTemplateAtchServiceImpl extends EgovAbstractServiceImpl implements SmTemplateAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmTemplateAtchServiceImpl.class);

	/** SmTemplateAtchDAO */
	@Resource(name = "smTemplateAtchDAO")
	private SmTemplateAtchDAO smTemplateAtchDAO;

	/**
	 * 메시지템플릿 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmTemplateAtch(SmTemplateAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		smTemplateAtchDAO.insertSmTemplateAtch(vo);
		return vo.getTemplateNo();
	}

	/**
	 * 메시지템플릿 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmTemplateAtch(SmTemplateAtchVO vo) throws Exception {
		smTemplateAtchDAO.updateSmTemplateAtch(vo);
	}

	/**
	 * 메시지템플릿 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmTemplateAtch(SmTemplateAtchVO vo) throws Exception {
		smTemplateAtchDAO.deleteSmTemplateAtch(vo);
	}

	/**
	 * 메시지템플릿 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateAtchVO
	 * @return 조회한 메시지템플릿 첨부
	 * @exception Exception
	 */
	@Override
	public SmTemplateAtchVO selectSmTemplateAtch(SmTemplateAtchVO vo) throws Exception {
		SmTemplateAtchVO resultVO = smTemplateAtchDAO.selectSmTemplateAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 메시지템플릿 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmTemplateAtchList(CmmDefaultVO searchVO) throws Exception {
		return smTemplateAtchDAO.selectSmTemplateAtchList(searchVO);
	}

	/**
	 * 메시지템플릿 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmTemplateAtchListTotCnt(CmmDefaultVO searchVO) {
		return smTemplateAtchDAO.selectSmTemplateAtchListTotCnt(searchVO);
	}

}
