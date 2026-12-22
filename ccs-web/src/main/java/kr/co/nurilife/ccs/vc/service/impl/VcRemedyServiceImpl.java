package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcRemedyService;
import kr.co.nurilife.ccs.vc.service.VcRemedyVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.vc.service.VcRemedyFlow;
import kr.co.nurilife.ccs.vc.service.VcRemedyValidator;

/**
 * @Class Name : VcRemedyServiceImpl.java
 * @Description : 개선과제 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     권혁진         최초생성
 * @ 2016.12.15     조은비         CSR-2016-0889 신규 상품 대응
 * @ 2018.06.21     오지은         CSR-2018-0758 화면 항목 변경
 * @ 2021.12.08     황보람         CSR-2021-0507 예외처리 보완
 * @ 2022.12.03     황보람         CSR-2022-0273 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcRemedyService")
public class VcRemedyServiceImpl extends EgovAbstractServiceImpl implements VcRemedyService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcRemedyServiceImpl.class);

	/** VcRemedyDAO */
	@Resource(name = "vcRemedyDAO")
	private VcRemedyDAO vcRemedyDAO;

	@Resource(name = "vcRemedyProcMapper")
	private VcRemedyProcMapper vcRemedyProcMapper;

	/**
	 * 개선과제을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcRemedyVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcRemedy(VcRemedyVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(VcRemedyFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		VcRemedyValidator.check(vo);
		vcRemedyDAO.insertVcRemedy(vo);
		return vo.getRemedyNo();
	}

	/**
	 * 개선과제을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcRemedyVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcRemedy(VcRemedyVO vo) throws Exception {
		VcRemedyVO saved = lock(vo);
		if (!VcRemedyFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(VcRemedyFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		VcRemedyValidator.check(vo);
		vcRemedyDAO.updateVcRemedy(vo);
	}

	/**
	 * 개선과제을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcRemedyVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcRemedy(VcRemedyVO vo) throws Exception {
		VcRemedyVO saved = lock(vo);
		if (!VcRemedyFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + VcRemedyFlow.RULE.stateName(saved.getStatCd()));
		}
		vcRemedyDAO.deleteVcRemedy(vo);
	}

	/**
	 * 개선과제을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyVO
	 * @return 조회한 개선과제
	 * @exception Exception
	 */
	@Override
	public VcRemedyVO selectVcRemedy(VcRemedyVO vo) throws Exception {
		VcRemedyVO resultVO = vcRemedyDAO.selectVcRemedy(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 개선과제 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcRemedyList(CmmDefaultVO searchVO) throws Exception {
		return vcRemedyDAO.selectVcRemedyList(searchVO);
	}

	/**
	 * 개선과제 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcRemedyListTotCnt(CmmDefaultVO searchVO) {
		return vcRemedyDAO.selectVcRemedyListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private VcRemedyVO lock(VcRemedyVO vo) throws Exception {
		VcRemedyVO saved = vcRemedyProcMapper.selectForUpdate(vo.getRemedyNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
