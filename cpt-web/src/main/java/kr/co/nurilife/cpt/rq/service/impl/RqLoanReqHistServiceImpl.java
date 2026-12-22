package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqLoanReqHistService;
import kr.co.nurilife.cpt.rq.service.RqLoanReqHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqLoanReqHistServiceImpl.java
 * @Description : 보험계약대출신청 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     황보람         최초생성
 * @ 2019.11.02     정수진         CSR-2019-0104 불필요 로그 정리
 * @ 2022.01.15     강민호         CSR-2022-0197 개인정보 마스킹 적용
 * @ 2023.10.15     강민호         CSR-2023-0254 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqLoanReqHistService")
public class RqLoanReqHistServiceImpl extends EgovAbstractServiceImpl implements RqLoanReqHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqLoanReqHistServiceImpl.class);

	/** RqLoanReqHistMapper */
	@Resource(name = "rqLoanReqHistMapper")
	private RqLoanReqHistMapper rqLoanReqHistMapper;

	/**
	 * 보험계약대출신청 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqLoanReqHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqLoanReqHist(RqLoanReqHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqLoanReqHistMapper.registRqLoanReqHist(vo);
		return vo.getLoanReqNo();
	}

	/**
	 * 보험계약대출신청 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqLoanReqHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqLoanReqHist(RqLoanReqHistVO vo) throws Exception {
		rqLoanReqHistMapper.modifyRqLoanReqHist(vo);
	}

	/**
	 * 보험계약대출신청 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqLoanReqHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqLoanReqHist(RqLoanReqHistVO vo) throws Exception {
		rqLoanReqHistMapper.removeRqLoanReqHist(vo);
	}

	/**
	 * 보험계약대출신청 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqLoanReqHistVO
	 * @return 조회한 보험계약대출신청 변경이력
	 * @exception Exception
	 */
	@Override
	public RqLoanReqHistVO retrieveRqLoanReqHist(RqLoanReqHistVO vo) throws Exception {
		RqLoanReqHistVO resultVO = rqLoanReqHistMapper.retrieveRqLoanReqHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험계약대출신청 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqLoanReqHistList(CmmDefaultVO searchVO) throws Exception {
		return rqLoanReqHistMapper.retrieveRqLoanReqHistList(searchVO);
	}

	/**
	 * 보험계약대출신청 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqLoanReqHistListCnt(CmmDefaultVO searchVO) {
		return rqLoanReqHistMapper.retrieveRqLoanReqHistListCnt(searchVO);
	}

}
