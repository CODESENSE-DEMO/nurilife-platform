package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmSmsTrgtService;
import kr.co.nurilife.ccs.sm.service.SmSmsTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SmSmsTrgtServiceImpl.java
 * @Description : 문자발송 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     이정민         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smSmsTrgtService")
public class SmSmsTrgtServiceImpl extends EgovAbstractServiceImpl implements SmSmsTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmSmsTrgtServiceImpl.class);

	/** SmSmsTrgtDAO */
	@Resource(name = "smSmsTrgtDAO")
	private SmSmsTrgtDAO smSmsTrgtDAO;

	/**
	 * 문자발송 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmSmsTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmSmsTrgt(SmSmsTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		smSmsTrgtDAO.insertSmSmsTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 문자발송 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmSmsTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmSmsTrgt(SmSmsTrgtVO vo) throws Exception {
		smSmsTrgtDAO.updateSmSmsTrgt(vo);
	}

	/**
	 * 문자발송 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmSmsTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmSmsTrgt(SmSmsTrgtVO vo) throws Exception {
		smSmsTrgtDAO.deleteSmSmsTrgt(vo);
	}

	/**
	 * 문자발송 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsTrgtVO
	 * @return 조회한 문자발송 처리대상
	 * @exception Exception
	 */
	@Override
	public SmSmsTrgtVO selectSmSmsTrgt(SmSmsTrgtVO vo) throws Exception {
		SmSmsTrgtVO resultVO = smSmsTrgtDAO.selectSmSmsTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 문자발송 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmSmsTrgtList(CmmDefaultVO searchVO) throws Exception {
		return smSmsTrgtDAO.selectSmSmsTrgtList(searchVO);
	}

	/**
	 * 문자발송 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmSmsTrgtListTotCnt(CmmDefaultVO searchVO) {
		return smSmsTrgtDAO.selectSmSmsTrgtListTotCnt(searchVO);
	}

}
