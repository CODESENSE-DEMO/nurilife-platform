package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpSubscriptionHistService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RpSubscriptionHistServiceImpl.java
 * @Description : 보고서구독 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     정수진         최초생성
 * @ 2022.05.04     한승우         CSR-2022-0244 성능 개선(인덱스 힌트 추가)
 * @ 2024.07.11     임재현         CSR-2024-0865 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpSubscriptionHistService")
public class RpSubscriptionHistServiceImpl extends EgovAbstractServiceImpl implements RpSubscriptionHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpSubscriptionHistServiceImpl.class);

	/** RpSubscriptionHistMapper */
	@Resource(name = "rpSubscriptionHistMapper")
	private RpSubscriptionHistMapper rpSubscriptionHistMapper;

	/**
	 * 보고서구독 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpSubscriptionHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpSubscriptionHist(RpSubscriptionHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rpSubscriptionHistMapper.registRpSubscriptionHist(vo);
		return vo.getSubscNo();
	}

	/**
	 * 보고서구독 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpSubscriptionHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpSubscriptionHist(RpSubscriptionHistVO vo) throws Exception {
		rpSubscriptionHistMapper.modifyRpSubscriptionHist(vo);
	}

	/**
	 * 보고서구독 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpSubscriptionHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpSubscriptionHist(RpSubscriptionHistVO vo) throws Exception {
		rpSubscriptionHistMapper.removeRpSubscriptionHist(vo);
	}

	/**
	 * 보고서구독 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpSubscriptionHistVO
	 * @return 조회한 보고서구독 변경이력
	 * @exception Exception
	 */
	@Override
	public RpSubscriptionHistVO retrieveRpSubscriptionHist(RpSubscriptionHistVO vo) throws Exception {
		RpSubscriptionHistVO resultVO = rpSubscriptionHistMapper.retrieveRpSubscriptionHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보고서구독 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpSubscriptionHistList(CmmDefaultVO searchVO) throws Exception {
		return rpSubscriptionHistMapper.retrieveRpSubscriptionHistList(searchVO);
	}

	/**
	 * 보고서구독 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpSubscriptionHistListCnt(CmmDefaultVO searchVO) {
		return rpSubscriptionHistMapper.retrieveRpSubscriptionHistListCnt(searchVO);
	}

}
