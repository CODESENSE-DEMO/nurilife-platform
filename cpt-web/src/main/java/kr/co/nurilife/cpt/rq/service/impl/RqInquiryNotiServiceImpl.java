package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqInquiryNotiService;
import kr.co.nurilife.cpt.rq.service.RqInquiryNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqInquiryNotiServiceImpl.java
 * @Description : 온라인문의 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     신미경         최초생성
 * @ 2020.01.05     이정민         CSR-2020-0463 페이징 오류 수정
 * @ 2021.03.07     김성훈         CSR-2021-0575 성능 개선(인덱스 힌트 추가)
 * @ 2022.02.22     임재현         CSR-2022-0585 금감원 지적사항 반영
 * @ 2024.04.17     이정민         CSR-2024-0120 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqInquiryNotiService")
public class RqInquiryNotiServiceImpl extends EgovAbstractServiceImpl implements RqInquiryNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqInquiryNotiServiceImpl.class);

	/** RqInquiryNotiMapper */
	@Resource(name = "rqInquiryNotiMapper")
	private RqInquiryNotiMapper rqInquiryNotiMapper;

	/**
	 * 온라인문의 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqInquiryNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqInquiryNoti(RqInquiryNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqInquiryNotiMapper.registRqInquiryNoti(vo);
		return vo.getInquiryNo();
	}

	/**
	 * 온라인문의 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqInquiryNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqInquiryNoti(RqInquiryNotiVO vo) throws Exception {
		rqInquiryNotiMapper.modifyRqInquiryNoti(vo);
	}

	/**
	 * 온라인문의 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqInquiryNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqInquiryNoti(RqInquiryNotiVO vo) throws Exception {
		rqInquiryNotiMapper.removeRqInquiryNoti(vo);
	}

	/**
	 * 온라인문의 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqInquiryNotiVO
	 * @return 조회한 온라인문의 통지
	 * @exception Exception
	 */
	@Override
	public RqInquiryNotiVO retrieveRqInquiryNoti(RqInquiryNotiVO vo) throws Exception {
		RqInquiryNotiVO resultVO = rqInquiryNotiMapper.retrieveRqInquiryNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 온라인문의 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인문의 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqInquiryNotiList(CmmDefaultVO searchVO) throws Exception {
		return rqInquiryNotiMapper.retrieveRqInquiryNotiList(searchVO);
	}

	/**
	 * 온라인문의 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인문의 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqInquiryNotiListCnt(CmmDefaultVO searchVO) {
		return rqInquiryNotiMapper.retrieveRqInquiryNotiListCnt(searchVO);
	}

}
