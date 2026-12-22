package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqLoanReqAtchService;
import kr.co.nurilife.cpt.rq.service.RqLoanReqAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqLoanReqAtchServiceImpl.java
 * @Description : 보험계약대출신청 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     김성훈         최초생성
 * @ 2019.06.14     윤태식         CSR-2019-0112 차세대 전환 대응
 * @ 2019.12.25     장혜린         CSR-2019-0813 상품 개정 반영
 * @ 2020.02.06     강민호         CSR-2020-0396 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqLoanReqAtchService")
public class RqLoanReqAtchServiceImpl extends EgovAbstractServiceImpl implements RqLoanReqAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqLoanReqAtchServiceImpl.class);

	/** RqLoanReqAtchMapper */
	@Resource(name = "rqLoanReqAtchMapper")
	private RqLoanReqAtchMapper rqLoanReqAtchMapper;

	/**
	 * 보험계약대출신청 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqLoanReqAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqLoanReqAtch(RqLoanReqAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqLoanReqAtchMapper.registRqLoanReqAtch(vo);
		return vo.getLoanReqNo();
	}

	/**
	 * 보험계약대출신청 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqLoanReqAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqLoanReqAtch(RqLoanReqAtchVO vo) throws Exception {
		rqLoanReqAtchMapper.modifyRqLoanReqAtch(vo);
	}

	/**
	 * 보험계약대출신청 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqLoanReqAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqLoanReqAtch(RqLoanReqAtchVO vo) throws Exception {
		rqLoanReqAtchMapper.removeRqLoanReqAtch(vo);
	}

	/**
	 * 보험계약대출신청 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqLoanReqAtchVO
	 * @return 조회한 보험계약대출신청 첨부
	 * @exception Exception
	 */
	@Override
	public RqLoanReqAtchVO retrieveRqLoanReqAtch(RqLoanReqAtchVO vo) throws Exception {
		RqLoanReqAtchVO resultVO = rqLoanReqAtchMapper.retrieveRqLoanReqAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험계약대출신청 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqLoanReqAtchList(CmmDefaultVO searchVO) throws Exception {
		return rqLoanReqAtchMapper.retrieveRqLoanReqAtchList(searchVO);
	}

	/**
	 * 보험계약대출신청 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqLoanReqAtchListCnt(CmmDefaultVO searchVO) {
		return rqLoanReqAtchMapper.retrieveRqLoanReqAtchListCnt(searchVO);
	}

}
