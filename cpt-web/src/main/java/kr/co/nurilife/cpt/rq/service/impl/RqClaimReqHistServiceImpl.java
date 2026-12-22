package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqClaimReqHistService;
import kr.co.nurilife.cpt.rq.service.RqClaimReqHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqClaimReqHistServiceImpl.java
 * @Description : 보험금청구 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     윤태식         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqClaimReqHistService")
public class RqClaimReqHistServiceImpl extends EgovAbstractServiceImpl implements RqClaimReqHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqClaimReqHistServiceImpl.class);

	/** RqClaimReqHistMapper */
	@Resource(name = "rqClaimReqHistMapper")
	private RqClaimReqHistMapper rqClaimReqHistMapper;

	/**
	 * 보험금청구 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqClaimReqHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqClaimReqHist(RqClaimReqHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqClaimReqHistMapper.registRqClaimReqHist(vo);
		return vo.getClaimReqNo();
	}

	/**
	 * 보험금청구 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqClaimReqHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqClaimReqHist(RqClaimReqHistVO vo) throws Exception {
		rqClaimReqHistMapper.modifyRqClaimReqHist(vo);
	}

	/**
	 * 보험금청구 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqClaimReqHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqClaimReqHist(RqClaimReqHistVO vo) throws Exception {
		rqClaimReqHistMapper.removeRqClaimReqHist(vo);
	}

	/**
	 * 보험금청구 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqClaimReqHistVO
	 * @return 조회한 보험금청구 변경이력
	 * @exception Exception
	 */
	@Override
	public RqClaimReqHistVO retrieveRqClaimReqHist(RqClaimReqHistVO vo) throws Exception {
		RqClaimReqHistVO resultVO = rqClaimReqHistMapper.retrieveRqClaimReqHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험금청구 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금청구 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqClaimReqHistList(CmmDefaultVO searchVO) throws Exception {
		return rqClaimReqHistMapper.retrieveRqClaimReqHistList(searchVO);
	}

	/**
	 * 보험금청구 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금청구 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqClaimReqHistListCnt(CmmDefaultVO searchVO) {
		return rqClaimReqHistMapper.retrieveRqClaimReqHistListCnt(searchVO);
	}

}
