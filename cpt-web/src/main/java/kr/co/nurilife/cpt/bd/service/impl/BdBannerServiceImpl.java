package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdBannerService;
import kr.co.nurilife.cpt.bd.service.BdBannerVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.bd.service.BdBannerFlow;
import kr.co.nurilife.cpt.bd.service.BdBannerValidator;

/**
 * @Class Name : BdBannerServiceImpl.java
 * @Description : 배너 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     신미경         최초생성
 * @ 2021.05.17     장혜린         CSR-2021-0597 컬럼 추가에 따른 수정
 * @ 2024.03.14     한승우         CSR-2024-0445 신규 상품 대응
 * @ 2024.05.22     강민호         CSR-2024-0503 컬럼 추가에 따른 수정
 * @ 2024.08.17     서준호         CSR-2024-0599 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdBannerService")
public class BdBannerServiceImpl extends EgovAbstractServiceImpl implements BdBannerService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdBannerServiceImpl.class);

	/** BdBannerMapper */
	@Resource(name = "bdBannerMapper")
	private BdBannerMapper bdBannerMapper;

	@Resource(name = "bdBannerProcMapper")
	private BdBannerProcMapper bdBannerProcMapper;

	/**
	 * 배너을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdBannerVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBdBanner(BdBannerVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(BdBannerFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		BdBannerValidator.check(vo);
		bdBannerMapper.registBdBanner(vo);
		return vo.getBannerNo();
	}

	/**
	 * 배너을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdBannerVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBdBanner(BdBannerVO vo) throws Exception {
		BdBannerVO saved = lock(vo);
		if (!BdBannerFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(BdBannerFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		BdBannerValidator.check(vo);
		bdBannerMapper.modifyBdBanner(vo);
	}

	/**
	 * 배너을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdBannerVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBdBanner(BdBannerVO vo) throws Exception {
		BdBannerVO saved = lock(vo);
		if (!BdBannerFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + BdBannerFlow.RULE.stateName(saved.getStatCd()));
		}
		bdBannerMapper.removeBdBanner(vo);
	}

	/**
	 * 배너을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdBannerVO
	 * @return 조회한 배너
	 * @exception Exception
	 */
	@Override
	public BdBannerVO retrieveBdBanner(BdBannerVO vo) throws Exception {
		BdBannerVO resultVO = bdBannerMapper.retrieveBdBanner(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 배너 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBdBannerList(CmmDefaultVO searchVO) throws Exception {
		return bdBannerMapper.retrieveBdBannerList(searchVO);
	}

	/**
	 * 배너 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBdBannerListCnt(CmmDefaultVO searchVO) {
		return bdBannerMapper.retrieveBdBannerListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private BdBannerVO lock(BdBannerVO vo) throws Exception {
		BdBannerVO saved = bdBannerProcMapper.selectForUpdate(vo.getBannerNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
