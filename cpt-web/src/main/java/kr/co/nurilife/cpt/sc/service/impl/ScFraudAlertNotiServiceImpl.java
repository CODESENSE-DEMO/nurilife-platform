package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertNotiService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ScFraudAlertNotiServiceImpl.java
 * @Description : 이상거래탐지 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     서준호         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scFraudAlertNotiService")
public class ScFraudAlertNotiServiceImpl extends EgovAbstractServiceImpl implements ScFraudAlertNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScFraudAlertNotiServiceImpl.class);

	/** ScFraudAlertNotiMapper */
	@Resource(name = "scFraudAlertNotiMapper")
	private ScFraudAlertNotiMapper scFraudAlertNotiMapper;

	/**
	 * 이상거래탐지 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScFraudAlertNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScFraudAlertNoti(ScFraudAlertNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		scFraudAlertNotiMapper.registScFraudAlertNoti(vo);
		return vo.getAlertNo();
	}

	/**
	 * 이상거래탐지 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScFraudAlertNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScFraudAlertNoti(ScFraudAlertNotiVO vo) throws Exception {
		scFraudAlertNotiMapper.modifyScFraudAlertNoti(vo);
	}

	/**
	 * 이상거래탐지 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScFraudAlertNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScFraudAlertNoti(ScFraudAlertNotiVO vo) throws Exception {
		scFraudAlertNotiMapper.removeScFraudAlertNoti(vo);
	}

	/**
	 * 이상거래탐지 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScFraudAlertNotiVO
	 * @return 조회한 이상거래탐지 통지
	 * @exception Exception
	 */
	@Override
	public ScFraudAlertNotiVO retrieveScFraudAlertNoti(ScFraudAlertNotiVO vo) throws Exception {
		ScFraudAlertNotiVO resultVO = scFraudAlertNotiMapper.retrieveScFraudAlertNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이상거래탐지 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScFraudAlertNotiList(CmmDefaultVO searchVO) throws Exception {
		return scFraudAlertNotiMapper.retrieveScFraudAlertNotiList(searchVO);
	}

	/**
	 * 이상거래탐지 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScFraudAlertNotiListCnt(CmmDefaultVO searchVO) {
		return scFraudAlertNotiMapper.retrieveScFraudAlertNotiListCnt(searchVO);
	}

}
