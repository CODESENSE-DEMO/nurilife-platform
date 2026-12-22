package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdLicenseService;
import kr.co.nurilife.sfa.ed.service.EdLicenseVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.ed.service.EdLicenseFlow;
import kr.co.nurilife.sfa.ed.service.EdLicenseValidator;

/**
 * @Class Name : EdLicenseServiceImpl.java
 * @Description : 판매자격 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     강민호         최초생성
 * @ 2021.09.26     임재현         CSR-2021-0362 신규 상품 대응
 * @ 2022.06.09     이정민         CSR-2022-0020 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edLicenseService")
public class EdLicenseServiceImpl extends EgovAbstractServiceImpl implements EdLicenseService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdLicenseServiceImpl.class);

	/** EdLicenseMapper */
	@Resource(name = "edLicenseMapper")
	private EdLicenseMapper edLicenseMapper;

	@Resource(name = "edLicenseProcMapper")
	private EdLicenseProcMapper edLicenseProcMapper;

	/**
	 * 판매자격을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdLicenseVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registEdLicense(EdLicenseVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(EdLicenseFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		EdLicenseValidator.check(vo);
		edLicenseMapper.registEdLicense(vo);
		return vo.getLicenseNo();
	}

	/**
	 * 판매자격을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdLicenseVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyEdLicense(EdLicenseVO vo) throws Exception {
		EdLicenseVO saved = lock(vo);
		if (!EdLicenseFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(EdLicenseFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		EdLicenseValidator.check(vo);
		edLicenseMapper.modifyEdLicense(vo);
	}

	/**
	 * 판매자격을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdLicenseVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeEdLicense(EdLicenseVO vo) throws Exception {
		EdLicenseVO saved = lock(vo);
		if (!EdLicenseFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + EdLicenseFlow.RULE.stateName(saved.getStatCd()));
		}
		edLicenseMapper.removeEdLicense(vo);
	}

	/**
	 * 판매자격을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdLicenseVO
	 * @return 조회한 판매자격
	 * @exception Exception
	 */
	@Override
	public EdLicenseVO retrieveEdLicense(EdLicenseVO vo) throws Exception {
		EdLicenseVO resultVO = edLicenseMapper.retrieveEdLicense(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 판매자격 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveEdLicenseList(CmmDefaultVO searchVO) throws Exception {
		return edLicenseMapper.retrieveEdLicenseList(searchVO);
	}

	/**
	 * 판매자격 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveEdLicenseListCnt(CmmDefaultVO searchVO) {
		return edLicenseMapper.retrieveEdLicenseListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private EdLicenseVO lock(EdLicenseVO vo) throws Exception {
		EdLicenseVO saved = edLicenseProcMapper.selectForUpdate(vo.getLicenseNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
