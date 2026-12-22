package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqAtchService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqSurrenderReqAtchServiceImpl.java
 * @Description : 해약신청 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.21     서준호         최초생성
 * @ 2021.01.22     박지영         CSR-2021-0789 컬럼 추가에 따른 수정
 * @ 2023.12.10     임재현         CSR-2023-0047 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqSurrenderReqAtchService")
public class RqSurrenderReqAtchServiceImpl extends EgovAbstractServiceImpl implements RqSurrenderReqAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqSurrenderReqAtchServiceImpl.class);

	/** RqSurrenderReqAtchMapper */
	@Resource(name = "rqSurrenderReqAtchMapper")
	private RqSurrenderReqAtchMapper rqSurrenderReqAtchMapper;

	/**
	 * 해약신청 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqSurrenderReqAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqSurrenderReqAtch(RqSurrenderReqAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqSurrenderReqAtchMapper.registRqSurrenderReqAtch(vo);
		return vo.getSurrReqNo();
	}

	/**
	 * 해약신청 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqSurrenderReqAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqSurrenderReqAtch(RqSurrenderReqAtchVO vo) throws Exception {
		rqSurrenderReqAtchMapper.modifyRqSurrenderReqAtch(vo);
	}

	/**
	 * 해약신청 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqSurrenderReqAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqSurrenderReqAtch(RqSurrenderReqAtchVO vo) throws Exception {
		rqSurrenderReqAtchMapper.removeRqSurrenderReqAtch(vo);
	}

	/**
	 * 해약신청 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqAtchVO
	 * @return 조회한 해약신청 첨부
	 * @exception Exception
	 */
	@Override
	public RqSurrenderReqAtchVO retrieveRqSurrenderReqAtch(RqSurrenderReqAtchVO vo) throws Exception {
		RqSurrenderReqAtchVO resultVO = rqSurrenderReqAtchMapper.retrieveRqSurrenderReqAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해약신청 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqSurrenderReqAtchList(CmmDefaultVO searchVO) throws Exception {
		return rqSurrenderReqAtchMapper.retrieveRqSurrenderReqAtchList(searchVO);
	}

	/**
	 * 해약신청 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqSurrenderReqAtchListCnt(CmmDefaultVO searchVO) {
		return rqSurrenderReqAtchMapper.retrieveRqSurrenderReqAtchListCnt(searchVO);
	}

}
