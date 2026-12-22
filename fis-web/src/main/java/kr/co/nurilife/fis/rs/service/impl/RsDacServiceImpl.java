package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsDacService;
import kr.co.nurilife.fis.rs.service.RsDacVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.rs.service.RsDacFlow;
import kr.co.nurilife.fis.rs.service.RsDacValidator;

/**
 * @Class Name : RsDacServiceImpl.java
 * @Description : 이연신계약비 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     정수진         최초생성
 * @ 2021.02.25     최동욱         CSR-2021-0151 화면 항목 변경
 * @ 2023.07.11     조은비         CSR-2023-0306 페이징 오류 수정
 * @ 2024.03.17     윤태식         CSR-2024-0641 차세대 전환 대응
 * @ 2024.04.19     권혁진         CSR-2024-0158 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsDacService")
public class RsDacServiceImpl extends EgovAbstractServiceImpl implements RsDacService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsDacServiceImpl.class);

	/** RsDacDAO */
	@Resource(name = "rsDacDAO")
	private RsDacDAO rsDacDAO;

	@Resource(name = "rsDacProcMapper")
	private RsDacProcMapper rsDacProcMapper;

	/**
	 * 이연신계약비을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsDacVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsDac(RsDacVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(RsDacFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		RsDacValidator.check(vo);
		rsDacDAO.insertRsDac(vo);
		return vo.getDacNo();
	}

	/**
	 * 이연신계약비을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsDacVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsDac(RsDacVO vo) throws Exception {
		RsDacVO saved = lock(vo);
		if (!RsDacFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(RsDacFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		RsDacValidator.check(vo);
		rsDacDAO.updateRsDac(vo);
	}

	/**
	 * 이연신계약비을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsDacVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsDac(RsDacVO vo) throws Exception {
		RsDacVO saved = lock(vo);
		if (!RsDacFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + RsDacFlow.RULE.stateName(saved.getStatCd()));
		}
		rsDacDAO.deleteRsDac(vo);
	}

	/**
	 * 이연신계약비을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacVO
	 * @return 조회한 이연신계약비
	 * @exception Exception
	 */
	@Override
	public RsDacVO selectRsDac(RsDacVO vo) throws Exception {
		RsDacVO resultVO = rsDacDAO.selectRsDac(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이연신계약비 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsDacList(CmmDefaultVO searchVO) throws Exception {
		return rsDacDAO.selectRsDacList(searchVO);
	}

	/**
	 * 이연신계약비 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsDacListTotCnt(CmmDefaultVO searchVO) {
		return rsDacDAO.selectRsDacListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private RsDacVO lock(RsDacVO vo) throws Exception {
		RsDacVO saved = rsDacProcMapper.selectForUpdate(vo.getDacNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
