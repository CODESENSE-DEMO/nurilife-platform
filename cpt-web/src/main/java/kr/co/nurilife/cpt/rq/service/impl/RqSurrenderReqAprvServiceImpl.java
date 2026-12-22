package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqAprvService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqSurrenderReqAprvServiceImpl.java
 * @Description : 해약신청 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     신미경         최초생성
 * @ 2019.04.28     오지은         CSR-2019-0170 컬럼 추가에 따른 수정
 * @ 2019.08.28     신미경         CSR-2019-0520 권한 체크 추가
 * @ 2020.03.02     오지은         CSR-2020-0249 화면 항목 변경
 * @ 2021.06.14     최동욱         CSR-2021-0213 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqSurrenderReqAprvService")
public class RqSurrenderReqAprvServiceImpl extends EgovAbstractServiceImpl implements RqSurrenderReqAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqSurrenderReqAprvServiceImpl.class);

	/** RqSurrenderReqAprvMapper */
	@Resource(name = "rqSurrenderReqAprvMapper")
	private RqSurrenderReqAprvMapper rqSurrenderReqAprvMapper;

	/**
	 * 해약신청 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqSurrenderReqAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqSurrenderReqAprv(RqSurrenderReqAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqSurrenderReqAprvMapper.registRqSurrenderReqAprv(vo);
		return vo.getSurrReqNo();
	}

	/**
	 * 해약신청 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqSurrenderReqAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqSurrenderReqAprv(RqSurrenderReqAprvVO vo) throws Exception {
		rqSurrenderReqAprvMapper.modifyRqSurrenderReqAprv(vo);
	}

	/**
	 * 해약신청 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqSurrenderReqAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqSurrenderReqAprv(RqSurrenderReqAprvVO vo) throws Exception {
		rqSurrenderReqAprvMapper.removeRqSurrenderReqAprv(vo);
	}

	/**
	 * 해약신청 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqAprvVO
	 * @return 조회한 해약신청 결재
	 * @exception Exception
	 */
	@Override
	public RqSurrenderReqAprvVO retrieveRqSurrenderReqAprv(RqSurrenderReqAprvVO vo) throws Exception {
		RqSurrenderReqAprvVO resultVO = rqSurrenderReqAprvMapper.retrieveRqSurrenderReqAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해약신청 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqSurrenderReqAprvList(CmmDefaultVO searchVO) throws Exception {
		return rqSurrenderReqAprvMapper.retrieveRqSurrenderReqAprvList(searchVO);
	}

	/**
	 * 해약신청 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqSurrenderReqAprvListCnt(CmmDefaultVO searchVO) {
		return rqSurrenderReqAprvMapper.retrieveRqSurrenderReqAprvListCnt(searchVO);
	}

}
