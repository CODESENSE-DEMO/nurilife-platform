package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpSubscriptionErrService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RpSubscriptionErrServiceImpl.java
 * @Description : 보고서구독 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     신미경         최초생성
 * @ 2018.01.21     조은비         CSR-2018-0594 페이징 오류 수정
 * @ 2018.03.27     임재현         CSR-2018-0653 컬럼 추가에 따른 수정
 * @ 2022.02.04     황보람         CSR-2022-0146 컬럼 추가에 따른 수정
 * @ 2023.09.11     강민호         CSR-2023-0507 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpSubscriptionErrService")
public class RpSubscriptionErrServiceImpl extends EgovAbstractServiceImpl implements RpSubscriptionErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpSubscriptionErrServiceImpl.class);

	/** RpSubscriptionErrMapper */
	@Resource(name = "rpSubscriptionErrMapper")
	private RpSubscriptionErrMapper rpSubscriptionErrMapper;

	/**
	 * 보고서구독 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpSubscriptionErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpSubscriptionErr(RpSubscriptionErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rpSubscriptionErrMapper.registRpSubscriptionErr(vo);
		return vo.getSubscNo();
	}

	/**
	 * 보고서구독 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpSubscriptionErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpSubscriptionErr(RpSubscriptionErrVO vo) throws Exception {
		rpSubscriptionErrMapper.modifyRpSubscriptionErr(vo);
	}

	/**
	 * 보고서구독 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpSubscriptionErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpSubscriptionErr(RpSubscriptionErrVO vo) throws Exception {
		rpSubscriptionErrMapper.removeRpSubscriptionErr(vo);
	}

	/**
	 * 보고서구독 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpSubscriptionErrVO
	 * @return 조회한 보고서구독 오류
	 * @exception Exception
	 */
	@Override
	public RpSubscriptionErrVO retrieveRpSubscriptionErr(RpSubscriptionErrVO vo) throws Exception {
		RpSubscriptionErrVO resultVO = rpSubscriptionErrMapper.retrieveRpSubscriptionErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보고서구독 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpSubscriptionErrList(CmmDefaultVO searchVO) throws Exception {
		return rpSubscriptionErrMapper.retrieveRpSubscriptionErrList(searchVO);
	}

	/**
	 * 보고서구독 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpSubscriptionErrListCnt(CmmDefaultVO searchVO) {
		return rpSubscriptionErrMapper.retrieveRpSubscriptionErrListCnt(searchVO);
	}

}
