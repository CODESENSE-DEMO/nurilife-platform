package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcComplaintService;
import kr.co.nurilife.ccs.vc.service.VcComplaintVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.vc.service.VcComplaintFlow;
import kr.co.nurilife.ccs.vc.service.VcComplaintValidator;

/**
 * @Class Name : VcComplaintServiceImpl.java
 * @Description : 민원 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     윤태식         최초생성
 * @ 2022.02.05     오지은         CSR-2022-0833 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcComplaintService")
public class VcComplaintServiceImpl extends EgovAbstractServiceImpl implements VcComplaintService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcComplaintServiceImpl.class);

	/** VcComplaintDAO */
	@Resource(name = "vcComplaintDAO")
	private VcComplaintDAO vcComplaintDAO;

	@Resource(name = "vcComplaintProcMapper")
	private VcComplaintProcMapper vcComplaintProcMapper;

	/**
	 * 민원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcComplaintVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcComplaint(VcComplaintVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(VcComplaintFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		VcComplaintValidator.check(vo);
		vcComplaintDAO.insertVcComplaint(vo);
		return vo.getComplaintNo();
	}

	/**
	 * 민원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcComplaintVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcComplaint(VcComplaintVO vo) throws Exception {
		VcComplaintVO saved = lock(vo);
		if (!VcComplaintFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(VcComplaintFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		VcComplaintValidator.check(vo);
		vcComplaintDAO.updateVcComplaint(vo);
	}

	/**
	 * 민원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcComplaintVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcComplaint(VcComplaintVO vo) throws Exception {
		VcComplaintVO saved = lock(vo);
		if (!VcComplaintFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + VcComplaintFlow.RULE.stateName(saved.getStatCd()));
		}
		vcComplaintDAO.deleteVcComplaint(vo);
	}

	/**
	 * 민원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintVO
	 * @return 조회한 민원
	 * @exception Exception
	 */
	@Override
	public VcComplaintVO selectVcComplaint(VcComplaintVO vo) throws Exception {
		VcComplaintVO resultVO = vcComplaintDAO.selectVcComplaint(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 민원 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcComplaintList(CmmDefaultVO searchVO) throws Exception {
		return vcComplaintDAO.selectVcComplaintList(searchVO);
	}

	/**
	 * 민원 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcComplaintListTotCnt(CmmDefaultVO searchVO) {
		return vcComplaintDAO.selectVcComplaintListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private VcComplaintVO lock(VcComplaintVO vo) throws Exception {
		VcComplaintVO saved = vcComplaintProcMapper.selectForUpdate(vo.getComplaintNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
