package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmTemplateHistService;
import kr.co.nurilife.ccs.sm.service.SmTemplateHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SmTemplateHistServiceImpl.java
 * @Description : 메시지템플릿 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     장혜린         최초생성
 * @ 2018.07.21     박지영         CSR-2018-0263 예외처리 보완
 * @ 2019.07.27     장혜린         CSR-2019-0765 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smTemplateHistService")
public class SmTemplateHistServiceImpl extends EgovAbstractServiceImpl implements SmTemplateHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmTemplateHistServiceImpl.class);

	/** SmTemplateHistDAO */
	@Resource(name = "smTemplateHistDAO")
	private SmTemplateHistDAO smTemplateHistDAO;

	/**
	 * 메시지템플릿 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmTemplateHist(SmTemplateHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		smTemplateHistDAO.insertSmTemplateHist(vo);
		return vo.getTemplateNo();
	}

	/**
	 * 메시지템플릿 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmTemplateHist(SmTemplateHistVO vo) throws Exception {
		smTemplateHistDAO.updateSmTemplateHist(vo);
	}

	/**
	 * 메시지템플릿 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmTemplateHist(SmTemplateHistVO vo) throws Exception {
		smTemplateHistDAO.deleteSmTemplateHist(vo);
	}

	/**
	 * 메시지템플릿 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateHistVO
	 * @return 조회한 메시지템플릿 변경이력
	 * @exception Exception
	 */
	@Override
	public SmTemplateHistVO selectSmTemplateHist(SmTemplateHistVO vo) throws Exception {
		SmTemplateHistVO resultVO = smTemplateHistDAO.selectSmTemplateHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 메시지템플릿 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmTemplateHistList(CmmDefaultVO searchVO) throws Exception {
		return smTemplateHistDAO.selectSmTemplateHistList(searchVO);
	}

	/**
	 * 메시지템플릿 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmTemplateHistListTotCnt(CmmDefaultVO searchVO) {
		return smTemplateHistDAO.selectSmTemplateHistListTotCnt(searchVO);
	}

}
