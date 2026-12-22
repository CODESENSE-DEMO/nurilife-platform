package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertErrService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ScFraudAlertErrServiceImpl.java
 * @Description : 이상거래탐지 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     신미경         최초생성
 * @ 2021.11.10     서준호         CSR-2021-0892 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scFraudAlertErrService")
public class ScFraudAlertErrServiceImpl extends EgovAbstractServiceImpl implements ScFraudAlertErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScFraudAlertErrServiceImpl.class);

	/** ScFraudAlertErrMapper */
	@Resource(name = "scFraudAlertErrMapper")
	private ScFraudAlertErrMapper scFraudAlertErrMapper;

	/**
	 * 이상거래탐지 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScFraudAlertErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScFraudAlertErr(ScFraudAlertErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		scFraudAlertErrMapper.registScFraudAlertErr(vo);
		return vo.getAlertNo();
	}

	/**
	 * 이상거래탐지 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScFraudAlertErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScFraudAlertErr(ScFraudAlertErrVO vo) throws Exception {
		scFraudAlertErrMapper.modifyScFraudAlertErr(vo);
	}

	/**
	 * 이상거래탐지 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScFraudAlertErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScFraudAlertErr(ScFraudAlertErrVO vo) throws Exception {
		scFraudAlertErrMapper.removeScFraudAlertErr(vo);
	}

	/**
	 * 이상거래탐지 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScFraudAlertErrVO
	 * @return 조회한 이상거래탐지 오류
	 * @exception Exception
	 */
	@Override
	public ScFraudAlertErrVO retrieveScFraudAlertErr(ScFraudAlertErrVO vo) throws Exception {
		ScFraudAlertErrVO resultVO = scFraudAlertErrMapper.retrieveScFraudAlertErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이상거래탐지 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScFraudAlertErrList(CmmDefaultVO searchVO) throws Exception {
		return scFraudAlertErrMapper.retrieveScFraudAlertErrList(searchVO);
	}

	/**
	 * 이상거래탐지 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScFraudAlertErrListCnt(CmmDefaultVO searchVO) {
		return scFraudAlertErrMapper.retrieveScFraudAlertErrListCnt(searchVO);
	}

}
