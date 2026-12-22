package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqInquiryErrService;
import kr.co.nurilife.cpt.rq.service.RqInquiryErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqInquiryErrServiceImpl.java
 * @Description : 온라인문의 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     정수진         최초생성
 * @ 2024.12.12     오지은         CSR-2024-0071 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqInquiryErrService")
public class RqInquiryErrServiceImpl extends EgovAbstractServiceImpl implements RqInquiryErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqInquiryErrServiceImpl.class);

	/** RqInquiryErrMapper */
	@Resource(name = "rqInquiryErrMapper")
	private RqInquiryErrMapper rqInquiryErrMapper;

	/**
	 * 온라인문의 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqInquiryErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqInquiryErr(RqInquiryErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqInquiryErrMapper.registRqInquiryErr(vo);
		return vo.getInquiryNo();
	}

	/**
	 * 온라인문의 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqInquiryErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqInquiryErr(RqInquiryErrVO vo) throws Exception {
		rqInquiryErrMapper.modifyRqInquiryErr(vo);
	}

	/**
	 * 온라인문의 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqInquiryErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqInquiryErr(RqInquiryErrVO vo) throws Exception {
		rqInquiryErrMapper.removeRqInquiryErr(vo);
	}

	/**
	 * 온라인문의 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqInquiryErrVO
	 * @return 조회한 온라인문의 오류
	 * @exception Exception
	 */
	@Override
	public RqInquiryErrVO retrieveRqInquiryErr(RqInquiryErrVO vo) throws Exception {
		RqInquiryErrVO resultVO = rqInquiryErrMapper.retrieveRqInquiryErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 온라인문의 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인문의 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqInquiryErrList(CmmDefaultVO searchVO) throws Exception {
		return rqInquiryErrMapper.retrieveRqInquiryErrList(searchVO);
	}

	/**
	 * 온라인문의 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인문의 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqInquiryErrListCnt(CmmDefaultVO searchVO) {
		return rqInquiryErrMapper.retrieveRqInquiryErrListCnt(searchVO);
	}

}
