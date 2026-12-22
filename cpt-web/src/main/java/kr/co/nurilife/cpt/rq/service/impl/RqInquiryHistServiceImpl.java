package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqInquiryHistService;
import kr.co.nurilife.cpt.rq.service.RqInquiryHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqInquiryHistServiceImpl.java
 * @Description : 온라인문의 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     박지영         최초생성
 * @ 2019.01.14     장혜린         CSR-2019-0249 불필요 로그 정리
 * @ 2020.12.13     최동욱         CSR-2020-0772 화면 항목 변경
 * @ 2021.12.19     최동욱         CSR-2021-0318 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqInquiryHistService")
public class RqInquiryHistServiceImpl extends EgovAbstractServiceImpl implements RqInquiryHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqInquiryHistServiceImpl.class);

	/** RqInquiryHistMapper */
	@Resource(name = "rqInquiryHistMapper")
	private RqInquiryHistMapper rqInquiryHistMapper;

	/**
	 * 온라인문의 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqInquiryHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqInquiryHist(RqInquiryHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqInquiryHistMapper.registRqInquiryHist(vo);
		return vo.getInquiryNo();
	}

	/**
	 * 온라인문의 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqInquiryHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqInquiryHist(RqInquiryHistVO vo) throws Exception {
		rqInquiryHistMapper.modifyRqInquiryHist(vo);
	}

	/**
	 * 온라인문의 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqInquiryHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqInquiryHist(RqInquiryHistVO vo) throws Exception {
		rqInquiryHistMapper.removeRqInquiryHist(vo);
	}

	/**
	 * 온라인문의 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqInquiryHistVO
	 * @return 조회한 온라인문의 변경이력
	 * @exception Exception
	 */
	@Override
	public RqInquiryHistVO retrieveRqInquiryHist(RqInquiryHistVO vo) throws Exception {
		RqInquiryHistVO resultVO = rqInquiryHistMapper.retrieveRqInquiryHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 온라인문의 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인문의 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqInquiryHistList(CmmDefaultVO searchVO) throws Exception {
		return rqInquiryHistMapper.retrieveRqInquiryHistList(searchVO);
	}

	/**
	 * 온라인문의 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인문의 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqInquiryHistListCnt(CmmDefaultVO searchVO) {
		return rqInquiryHistMapper.retrieveRqInquiryHistListCnt(searchVO);
	}

}
