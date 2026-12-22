package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqHistService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqSurrenderReqHistServiceImpl.java
 * @Description : 해약신청 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.12     임재현         최초생성
 * @ 2019.02.04     신미경         CSR-2019-0335 정렬순서 변경
 * @ 2020.07.23     오지은         CSR-2020-0585 상품 개정 반영
 * @ 2021.02.13     정수진         CSR-2021-0086 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqSurrenderReqHistService")
public class RqSurrenderReqHistServiceImpl extends EgovAbstractServiceImpl implements RqSurrenderReqHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqSurrenderReqHistServiceImpl.class);

	/** RqSurrenderReqHistMapper */
	@Resource(name = "rqSurrenderReqHistMapper")
	private RqSurrenderReqHistMapper rqSurrenderReqHistMapper;

	/**
	 * 해약신청 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqSurrenderReqHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqSurrenderReqHist(RqSurrenderReqHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqSurrenderReqHistMapper.registRqSurrenderReqHist(vo);
		return vo.getSurrReqNo();
	}

	/**
	 * 해약신청 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqSurrenderReqHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqSurrenderReqHist(RqSurrenderReqHistVO vo) throws Exception {
		rqSurrenderReqHistMapper.modifyRqSurrenderReqHist(vo);
	}

	/**
	 * 해약신청 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqSurrenderReqHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqSurrenderReqHist(RqSurrenderReqHistVO vo) throws Exception {
		rqSurrenderReqHistMapper.removeRqSurrenderReqHist(vo);
	}

	/**
	 * 해약신청 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqHistVO
	 * @return 조회한 해약신청 변경이력
	 * @exception Exception
	 */
	@Override
	public RqSurrenderReqHistVO retrieveRqSurrenderReqHist(RqSurrenderReqHistVO vo) throws Exception {
		RqSurrenderReqHistVO resultVO = rqSurrenderReqHistMapper.retrieveRqSurrenderReqHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해약신청 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqSurrenderReqHistList(CmmDefaultVO searchVO) throws Exception {
		return rqSurrenderReqHistMapper.retrieveRqSurrenderReqHistList(searchVO);
	}

	/**
	 * 해약신청 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqSurrenderReqHistListCnt(CmmDefaultVO searchVO) {
		return rqSurrenderReqHistMapper.retrieveRqSurrenderReqHistListCnt(searchVO);
	}

}
