package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqInquiryAtchService;
import kr.co.nurilife.cpt.rq.service.RqInquiryAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqInquiryAtchServiceImpl.java
 * @Description : 온라인문의 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     정수진         최초생성
 * @ 2020.01.05     서준호         CSR-2020-0168 정렬순서 변경
 * @ 2020.07.11     강민호         CSR-2020-0020 상품 개정 반영
 * @ 2020.11.20     신미경         CSR-2020-0697 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqInquiryAtchService")
public class RqInquiryAtchServiceImpl extends EgovAbstractServiceImpl implements RqInquiryAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqInquiryAtchServiceImpl.class);

	/** RqInquiryAtchMapper */
	@Resource(name = "rqInquiryAtchMapper")
	private RqInquiryAtchMapper rqInquiryAtchMapper;

	/**
	 * 온라인문의 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqInquiryAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqInquiryAtch(RqInquiryAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqInquiryAtchMapper.registRqInquiryAtch(vo);
		return vo.getInquiryNo();
	}

	/**
	 * 온라인문의 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqInquiryAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqInquiryAtch(RqInquiryAtchVO vo) throws Exception {
		rqInquiryAtchMapper.modifyRqInquiryAtch(vo);
	}

	/**
	 * 온라인문의 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqInquiryAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqInquiryAtch(RqInquiryAtchVO vo) throws Exception {
		rqInquiryAtchMapper.removeRqInquiryAtch(vo);
	}

	/**
	 * 온라인문의 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqInquiryAtchVO
	 * @return 조회한 온라인문의 첨부
	 * @exception Exception
	 */
	@Override
	public RqInquiryAtchVO retrieveRqInquiryAtch(RqInquiryAtchVO vo) throws Exception {
		RqInquiryAtchVO resultVO = rqInquiryAtchMapper.retrieveRqInquiryAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 온라인문의 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인문의 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqInquiryAtchList(CmmDefaultVO searchVO) throws Exception {
		return rqInquiryAtchMapper.retrieveRqInquiryAtchList(searchVO);
	}

	/**
	 * 온라인문의 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인문의 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqInquiryAtchListCnt(CmmDefaultVO searchVO) {
		return rqInquiryAtchMapper.retrieveRqInquiryAtchListCnt(searchVO);
	}

}
