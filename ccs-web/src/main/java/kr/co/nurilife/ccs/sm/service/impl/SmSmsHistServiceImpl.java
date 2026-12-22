package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmSmsHistService;
import kr.co.nurilife.ccs.sm.service.SmSmsHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SmSmsHistServiceImpl.java
 * @Description : 문자발송 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     서준호         최초생성
 * @ 2014.08.26     황보람         CSR-2014-0065 권한 체크 추가
 * @ 2018.09.11     강민호         CSR-2018-0416 예외처리 보완
 * @ 2021.05.14     윤태식         CSR-2021-0431 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smSmsHistService")
public class SmSmsHistServiceImpl extends EgovAbstractServiceImpl implements SmSmsHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmSmsHistServiceImpl.class);

	/** SmSmsHistDAO */
	@Resource(name = "smSmsHistDAO")
	private SmSmsHistDAO smSmsHistDAO;

	/**
	 * 문자발송 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmSmsHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmSmsHist(SmSmsHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		smSmsHistDAO.insertSmSmsHist(vo);
		return vo.getSmsNo();
	}

	/**
	 * 문자발송 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmSmsHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmSmsHist(SmSmsHistVO vo) throws Exception {
		smSmsHistDAO.updateSmSmsHist(vo);
	}

	/**
	 * 문자발송 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmSmsHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmSmsHist(SmSmsHistVO vo) throws Exception {
		smSmsHistDAO.deleteSmSmsHist(vo);
	}

	/**
	 * 문자발송 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsHistVO
	 * @return 조회한 문자발송 변경이력
	 * @exception Exception
	 */
	@Override
	public SmSmsHistVO selectSmSmsHist(SmSmsHistVO vo) throws Exception {
		SmSmsHistVO resultVO = smSmsHistDAO.selectSmSmsHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 문자발송 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmSmsHistList(CmmDefaultVO searchVO) throws Exception {
		return smSmsHistDAO.selectSmSmsHistList(searchVO);
	}

	/**
	 * 문자발송 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmSmsHistListTotCnt(CmmDefaultVO searchVO) {
		return smSmsHistDAO.selectSmSmsHistListTotCnt(searchVO);
	}

}
