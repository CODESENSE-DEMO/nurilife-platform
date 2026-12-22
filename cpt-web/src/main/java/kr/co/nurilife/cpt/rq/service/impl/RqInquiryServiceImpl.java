package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqInquiryService;
import kr.co.nurilife.cpt.rq.service.RqInquiryVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.rq.service.RqInquiryFlow;
import kr.co.nurilife.cpt.rq.service.RqInquiryValidator;

/**
 * @Class Name : RqInquiryServiceImpl.java
 * @Description : 온라인문의 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     신미경         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqInquiryService")
public class RqInquiryServiceImpl extends EgovAbstractServiceImpl implements RqInquiryService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqInquiryServiceImpl.class);

	/** RqInquiryMapper */
	@Resource(name = "rqInquiryMapper")
	private RqInquiryMapper rqInquiryMapper;

	@Resource(name = "rqInquiryProcMapper")
	private RqInquiryProcMapper rqInquiryProcMapper;

	/**
	 * 온라인문의을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqInquiryVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqInquiry(RqInquiryVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(RqInquiryFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		RqInquiryValidator.check(vo);
		rqInquiryMapper.registRqInquiry(vo);
		return vo.getInquiryNo();
	}

	/**
	 * 온라인문의을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqInquiryVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqInquiry(RqInquiryVO vo) throws Exception {
		RqInquiryVO saved = lock(vo);
		if (!RqInquiryFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(RqInquiryFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		RqInquiryValidator.check(vo);
		rqInquiryMapper.modifyRqInquiry(vo);
	}

	/**
	 * 온라인문의을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqInquiryVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqInquiry(RqInquiryVO vo) throws Exception {
		RqInquiryVO saved = lock(vo);
		if (!RqInquiryFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + RqInquiryFlow.RULE.stateName(saved.getStatCd()));
		}
		rqInquiryMapper.removeRqInquiry(vo);
	}

	/**
	 * 온라인문의을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqInquiryVO
	 * @return 조회한 온라인문의
	 * @exception Exception
	 */
	@Override
	public RqInquiryVO retrieveRqInquiry(RqInquiryVO vo) throws Exception {
		RqInquiryVO resultVO = rqInquiryMapper.retrieveRqInquiry(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 온라인문의 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인문의 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqInquiryList(CmmDefaultVO searchVO) throws Exception {
		return rqInquiryMapper.retrieveRqInquiryList(searchVO);
	}

	/**
	 * 온라인문의 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인문의 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqInquiryListCnt(CmmDefaultVO searchVO) {
		return rqInquiryMapper.retrieveRqInquiryListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private RqInquiryVO lock(RqInquiryVO vo) throws Exception {
		RqInquiryVO saved = rqInquiryProcMapper.selectForUpdate(vo.getInquiryNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
