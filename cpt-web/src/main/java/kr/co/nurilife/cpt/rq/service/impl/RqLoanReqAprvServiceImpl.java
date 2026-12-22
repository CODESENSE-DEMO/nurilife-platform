package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqLoanReqAprvService;
import kr.co.nurilife.cpt.rq.service.RqLoanReqAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqLoanReqAprvServiceImpl.java
 * @Description : 보험계약대출신청 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     김성훈         최초생성
 * @ 2019.07.21     임재현         CSR-2019-0856 금감원 지적사항 반영
 * @ 2020.04.12     이정민         CSR-2020-0601 금감원 지적사항 반영
 * @ 2021.12.01     이정민         CSR-2021-0832 신규 상품 대응
 * @ 2023.08.09     박지영         CSR-2023-0010 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqLoanReqAprvService")
public class RqLoanReqAprvServiceImpl extends EgovAbstractServiceImpl implements RqLoanReqAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqLoanReqAprvServiceImpl.class);

	/** RqLoanReqAprvMapper */
	@Resource(name = "rqLoanReqAprvMapper")
	private RqLoanReqAprvMapper rqLoanReqAprvMapper;

	/**
	 * 보험계약대출신청 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqLoanReqAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqLoanReqAprv(RqLoanReqAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqLoanReqAprvMapper.registRqLoanReqAprv(vo);
		return vo.getLoanReqNo();
	}

	/**
	 * 보험계약대출신청 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqLoanReqAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqLoanReqAprv(RqLoanReqAprvVO vo) throws Exception {
		rqLoanReqAprvMapper.modifyRqLoanReqAprv(vo);
	}

	/**
	 * 보험계약대출신청 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqLoanReqAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqLoanReqAprv(RqLoanReqAprvVO vo) throws Exception {
		rqLoanReqAprvMapper.removeRqLoanReqAprv(vo);
	}

	/**
	 * 보험계약대출신청 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqLoanReqAprvVO
	 * @return 조회한 보험계약대출신청 결재
	 * @exception Exception
	 */
	@Override
	public RqLoanReqAprvVO retrieveRqLoanReqAprv(RqLoanReqAprvVO vo) throws Exception {
		RqLoanReqAprvVO resultVO = rqLoanReqAprvMapper.retrieveRqLoanReqAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험계약대출신청 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqLoanReqAprvList(CmmDefaultVO searchVO) throws Exception {
		return rqLoanReqAprvMapper.retrieveRqLoanReqAprvList(searchVO);
	}

	/**
	 * 보험계약대출신청 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqLoanReqAprvListCnt(CmmDefaultVO searchVO) {
		return rqLoanReqAprvMapper.retrieveRqLoanReqAprvListCnt(searchVO);
	}

}
