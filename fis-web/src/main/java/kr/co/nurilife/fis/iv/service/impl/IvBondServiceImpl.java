package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvBondService;
import kr.co.nurilife.fis.iv.service.IvBondVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.iv.service.IvBondFlow;
import kr.co.nurilife.fis.iv.service.IvBondValidator;

/**
 * @Class Name : IvBondServiceImpl.java
 * @Description : 채권투자 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     장혜린         최초생성
 * @ 2013.01.20     이정민         CSR-2013-0313 불필요 로그 정리
 * @ 2016.10.23     황보람         CSR-2016-0682 화면 항목 변경
 * @ 2023.08.18     한승우         CSR-2023-0736 조회조건 추가
 * @ 2023.12.05     한승우         CSR-2023-0045 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivBondService")
public class IvBondServiceImpl extends EgovAbstractServiceImpl implements IvBondService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvBondServiceImpl.class);

	/** IvBondDAO */
	@Resource(name = "ivBondDAO")
	private IvBondDAO ivBondDAO;

	@Resource(name = "ivBondProcMapper")
	private IvBondProcMapper ivBondProcMapper;

	/**
	 * 채권투자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvBondVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvBond(IvBondVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(IvBondFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		IvBondValidator.check(vo);
		ivBondDAO.insertIvBond(vo);
		return vo.getBondNo();
	}

	/**
	 * 채권투자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvBondVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvBond(IvBondVO vo) throws Exception {
		IvBondVO saved = lock(vo);
		if (!IvBondFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(IvBondFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		IvBondValidator.check(vo);
		ivBondDAO.updateIvBond(vo);
	}

	/**
	 * 채권투자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvBondVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvBond(IvBondVO vo) throws Exception {
		IvBondVO saved = lock(vo);
		if (!IvBondFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + IvBondFlow.RULE.stateName(saved.getStatCd()));
		}
		ivBondDAO.deleteIvBond(vo);
	}

	/**
	 * 채권투자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondVO
	 * @return 조회한 채권투자
	 * @exception Exception
	 */
	@Override
	public IvBondVO selectIvBond(IvBondVO vo) throws Exception {
		IvBondVO resultVO = ivBondDAO.selectIvBond(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 채권투자 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvBondList(CmmDefaultVO searchVO) throws Exception {
		return ivBondDAO.selectIvBondList(searchVO);
	}

	/**
	 * 채권투자 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvBondListTotCnt(CmmDefaultVO searchVO) {
		return ivBondDAO.selectIvBondListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private IvBondVO lock(IvBondVO vo) throws Exception {
		IvBondVO saved = ivBondProcMapper.selectForUpdate(vo.getBondNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
