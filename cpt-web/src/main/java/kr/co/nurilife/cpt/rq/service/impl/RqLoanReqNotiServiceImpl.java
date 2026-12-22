package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqLoanReqNotiService;
import kr.co.nurilife.cpt.rq.service.RqLoanReqNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqLoanReqNotiServiceImpl.java
 * @Description : 보험계약대출신청 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     권혁진         최초생성
 * @ 2020.10.22     윤태식         CSR-2020-0779 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqLoanReqNotiService")
public class RqLoanReqNotiServiceImpl extends EgovAbstractServiceImpl implements RqLoanReqNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqLoanReqNotiServiceImpl.class);

	/** RqLoanReqNotiMapper */
	@Resource(name = "rqLoanReqNotiMapper")
	private RqLoanReqNotiMapper rqLoanReqNotiMapper;

	/**
	 * 보험계약대출신청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqLoanReqNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqLoanReqNoti(RqLoanReqNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqLoanReqNotiMapper.registRqLoanReqNoti(vo);
		return vo.getLoanReqNo();
	}

	/**
	 * 보험계약대출신청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqLoanReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqLoanReqNoti(RqLoanReqNotiVO vo) throws Exception {
		rqLoanReqNotiMapper.modifyRqLoanReqNoti(vo);
	}

	/**
	 * 보험계약대출신청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqLoanReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqLoanReqNoti(RqLoanReqNotiVO vo) throws Exception {
		rqLoanReqNotiMapper.removeRqLoanReqNoti(vo);
	}

	/**
	 * 보험계약대출신청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqLoanReqNotiVO
	 * @return 조회한 보험계약대출신청 통지
	 * @exception Exception
	 */
	@Override
	public RqLoanReqNotiVO retrieveRqLoanReqNoti(RqLoanReqNotiVO vo) throws Exception {
		RqLoanReqNotiVO resultVO = rqLoanReqNotiMapper.retrieveRqLoanReqNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험계약대출신청 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqLoanReqNotiList(CmmDefaultVO searchVO) throws Exception {
		return rqLoanReqNotiMapper.retrieveRqLoanReqNotiList(searchVO);
	}

	/**
	 * 보험계약대출신청 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqLoanReqNotiListCnt(CmmDefaultVO searchVO) {
		return rqLoanReqNotiMapper.retrieveRqLoanReqNotiListCnt(searchVO);
	}

}
