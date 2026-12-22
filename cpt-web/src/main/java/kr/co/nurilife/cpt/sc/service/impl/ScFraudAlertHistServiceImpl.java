package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertHistService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ScFraudAlertHistServiceImpl.java
 * @Description : 이상거래탐지 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     황보람         최초생성
 * @ 2020.12.16     한승우         CSR-2020-0591 권한 체크 추가
 * @ 2022.04.21     황보람         CSR-2022-0843 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scFraudAlertHistService")
public class ScFraudAlertHistServiceImpl extends EgovAbstractServiceImpl implements ScFraudAlertHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScFraudAlertHistServiceImpl.class);

	/** ScFraudAlertHistMapper */
	@Resource(name = "scFraudAlertHistMapper")
	private ScFraudAlertHistMapper scFraudAlertHistMapper;

	/**
	 * 이상거래탐지 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScFraudAlertHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScFraudAlertHist(ScFraudAlertHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		scFraudAlertHistMapper.registScFraudAlertHist(vo);
		return vo.getAlertNo();
	}

	/**
	 * 이상거래탐지 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScFraudAlertHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScFraudAlertHist(ScFraudAlertHistVO vo) throws Exception {
		scFraudAlertHistMapper.modifyScFraudAlertHist(vo);
	}

	/**
	 * 이상거래탐지 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScFraudAlertHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScFraudAlertHist(ScFraudAlertHistVO vo) throws Exception {
		scFraudAlertHistMapper.removeScFraudAlertHist(vo);
	}

	/**
	 * 이상거래탐지 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScFraudAlertHistVO
	 * @return 조회한 이상거래탐지 변경이력
	 * @exception Exception
	 */
	@Override
	public ScFraudAlertHistVO retrieveScFraudAlertHist(ScFraudAlertHistVO vo) throws Exception {
		ScFraudAlertHistVO resultVO = scFraudAlertHistMapper.retrieveScFraudAlertHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이상거래탐지 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScFraudAlertHistList(CmmDefaultVO searchVO) throws Exception {
		return scFraudAlertHistMapper.retrieveScFraudAlertHistList(searchVO);
	}

	/**
	 * 이상거래탐지 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScFraudAlertHistListCnt(CmmDefaultVO searchVO) {
		return scFraudAlertHistMapper.retrieveScFraudAlertHistListCnt(searchVO);
	}

}
