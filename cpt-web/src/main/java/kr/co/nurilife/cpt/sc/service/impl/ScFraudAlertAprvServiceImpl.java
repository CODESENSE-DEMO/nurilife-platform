package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertAprvService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ScFraudAlertAprvServiceImpl.java
 * @Description : 이상거래탐지 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     김성훈         최초생성
 * @ 2019.02.16     윤태식         CSR-2019-0045 검색조건 기본값 변경
 * @ 2020.09.14     윤태식         CSR-2020-0802 상품 개정 반영
 * @ 2021.11.27     서준호         CSR-2021-0104 불필요 로그 정리
 * @ 2022.09.20     이정민         CSR-2022-0696 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scFraudAlertAprvService")
public class ScFraudAlertAprvServiceImpl extends EgovAbstractServiceImpl implements ScFraudAlertAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScFraudAlertAprvServiceImpl.class);

	/** ScFraudAlertAprvMapper */
	@Resource(name = "scFraudAlertAprvMapper")
	private ScFraudAlertAprvMapper scFraudAlertAprvMapper;

	/**
	 * 이상거래탐지 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScFraudAlertAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScFraudAlertAprv(ScFraudAlertAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		scFraudAlertAprvMapper.registScFraudAlertAprv(vo);
		return vo.getAlertNo();
	}

	/**
	 * 이상거래탐지 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScFraudAlertAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScFraudAlertAprv(ScFraudAlertAprvVO vo) throws Exception {
		scFraudAlertAprvMapper.modifyScFraudAlertAprv(vo);
	}

	/**
	 * 이상거래탐지 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScFraudAlertAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScFraudAlertAprv(ScFraudAlertAprvVO vo) throws Exception {
		scFraudAlertAprvMapper.removeScFraudAlertAprv(vo);
	}

	/**
	 * 이상거래탐지 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScFraudAlertAprvVO
	 * @return 조회한 이상거래탐지 결재
	 * @exception Exception
	 */
	@Override
	public ScFraudAlertAprvVO retrieveScFraudAlertAprv(ScFraudAlertAprvVO vo) throws Exception {
		ScFraudAlertAprvVO resultVO = scFraudAlertAprvMapper.retrieveScFraudAlertAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이상거래탐지 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScFraudAlertAprvList(CmmDefaultVO searchVO) throws Exception {
		return scFraudAlertAprvMapper.retrieveScFraudAlertAprvList(searchVO);
	}

	/**
	 * 이상거래탐지 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScFraudAlertAprvListCnt(CmmDefaultVO searchVO) {
		return scFraudAlertAprvMapper.retrieveScFraudAlertAprvListCnt(searchVO);
	}

}
