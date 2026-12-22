package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcDisputeService;
import kr.co.nurilife.ccs.vc.service.VcDisputeVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.vc.service.VcDisputeFlow;
import kr.co.nurilife.ccs.vc.service.VcDisputeValidator;

/**
 * @Class Name : VcDisputeServiceImpl.java
 * @Description : 분쟁조정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.08     한승우         최초생성
 * @ 2014.11.03     장혜린         CSR-2014-0782 검색조건 기본값 변경
 * @ 2015.04.19     정수진         CSR-2015-0243 컬럼 추가에 따른 수정
 * @ 2016.03.04     장혜린         CSR-2016-0433 성능 개선(인덱스 힌트 추가)
 * @ 2018.07.11     황보람         CSR-2018-0519 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcDisputeService")
public class VcDisputeServiceImpl extends EgovAbstractServiceImpl implements VcDisputeService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcDisputeServiceImpl.class);

	/** VcDisputeDAO */
	@Resource(name = "vcDisputeDAO")
	private VcDisputeDAO vcDisputeDAO;

	@Resource(name = "vcDisputeProcMapper")
	private VcDisputeProcMapper vcDisputeProcMapper;

	/**
	 * 분쟁조정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcDisputeVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcDispute(VcDisputeVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(VcDisputeFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		VcDisputeValidator.check(vo);
		vcDisputeDAO.insertVcDispute(vo);
		return vo.getDisputeNo();
	}

	/**
	 * 분쟁조정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcDisputeVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcDispute(VcDisputeVO vo) throws Exception {
		VcDisputeVO saved = lock(vo);
		if (!VcDisputeFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(VcDisputeFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		VcDisputeValidator.check(vo);
		vcDisputeDAO.updateVcDispute(vo);
	}

	/**
	 * 분쟁조정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcDisputeVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcDispute(VcDisputeVO vo) throws Exception {
		VcDisputeVO saved = lock(vo);
		if (!VcDisputeFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + VcDisputeFlow.RULE.stateName(saved.getStatCd()));
		}
		vcDisputeDAO.deleteVcDispute(vo);
	}

	/**
	 * 분쟁조정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeVO
	 * @return 조회한 분쟁조정
	 * @exception Exception
	 */
	@Override
	public VcDisputeVO selectVcDispute(VcDisputeVO vo) throws Exception {
		VcDisputeVO resultVO = vcDisputeDAO.selectVcDispute(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 분쟁조정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcDisputeList(CmmDefaultVO searchVO) throws Exception {
		return vcDisputeDAO.selectVcDisputeList(searchVO);
	}

	/**
	 * 분쟁조정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcDisputeListTotCnt(CmmDefaultVO searchVO) {
		return vcDisputeDAO.selectVcDisputeListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private VcDisputeVO lock(VcDisputeVO vo) throws Exception {
		VcDisputeVO saved = vcDisputeProcMapper.selectForUpdate(vo.getDisputeNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
