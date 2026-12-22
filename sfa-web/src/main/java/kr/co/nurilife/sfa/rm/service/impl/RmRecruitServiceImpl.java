package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmRecruitService;
import kr.co.nurilife.sfa.rm.service.RmRecruitVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.rm.service.RmRecruitFlow;
import kr.co.nurilife.sfa.rm.service.RmRecruitValidator;

/**
 * @Class Name : RmRecruitServiceImpl.java
 * @Description : 위촉 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.27     최동욱         최초생성
 * @ 2018.02.07     서준호         CSR-2018-0832 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmRecruitService")
public class RmRecruitServiceImpl extends EgovAbstractServiceImpl implements RmRecruitService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmRecruitServiceImpl.class);

	/** RmRecruitMapper */
	@Resource(name = "rmRecruitMapper")
	private RmRecruitMapper rmRecruitMapper;

	@Resource(name = "rmRecruitProcMapper")
	private RmRecruitProcMapper rmRecruitProcMapper;

	/**
	 * 위촉을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmRecruitVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmRecruit(RmRecruitVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(RmRecruitFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		RmRecruitValidator.check(vo);
		rmRecruitMapper.registRmRecruit(vo);
		return vo.getRecruitNo();
	}

	/**
	 * 위촉을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmRecruitVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmRecruit(RmRecruitVO vo) throws Exception {
		RmRecruitVO saved = lock(vo);
		if (!RmRecruitFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(RmRecruitFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		RmRecruitValidator.check(vo);
		rmRecruitMapper.modifyRmRecruit(vo);
	}

	/**
	 * 위촉을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmRecruitVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmRecruit(RmRecruitVO vo) throws Exception {
		RmRecruitVO saved = lock(vo);
		if (!RmRecruitFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + RmRecruitFlow.RULE.stateName(saved.getStatCd()));
		}
		rmRecruitMapper.removeRmRecruit(vo);
	}

	/**
	 * 위촉을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmRecruitVO
	 * @return 조회한 위촉
	 * @exception Exception
	 */
	@Override
	public RmRecruitVO retrieveRmRecruit(RmRecruitVO vo) throws Exception {
		RmRecruitVO resultVO = rmRecruitMapper.retrieveRmRecruit(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 위촉 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmRecruitList(CmmDefaultVO searchVO) throws Exception {
		return rmRecruitMapper.retrieveRmRecruitList(searchVO);
	}

	/**
	 * 위촉 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmRecruitListCnt(CmmDefaultVO searchVO) {
		return rmRecruitMapper.retrieveRmRecruitListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private RmRecruitVO lock(RmRecruitVO vo) throws Exception {
		RmRecruitVO saved = rmRecruitProcMapper.selectForUpdate(vo.getRecruitNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
