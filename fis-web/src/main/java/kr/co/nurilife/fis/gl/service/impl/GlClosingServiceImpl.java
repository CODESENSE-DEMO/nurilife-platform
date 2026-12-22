package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlClosingService;
import kr.co.nurilife.fis.gl.service.GlClosingVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.gl.service.GlClosingFlow;
import kr.co.nurilife.fis.gl.service.GlClosingValidator;

/**
 * @Class Name : GlClosingServiceImpl.java
 * @Description : 결산작업 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     임재현         최초생성
 * @ 2018.12.06     김성훈         CSR-2018-0396 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glClosingService")
public class GlClosingServiceImpl extends EgovAbstractServiceImpl implements GlClosingService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlClosingServiceImpl.class);

	/** GlClosingDAO */
	@Resource(name = "glClosingDAO")
	private GlClosingDAO glClosingDAO;

	@Resource(name = "glClosingProcMapper")
	private GlClosingProcMapper glClosingProcMapper;

	/**
	 * 결산작업을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlClosing(GlClosingVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(GlClosingFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		GlClosingValidator.check(vo);
		glClosingDAO.insertGlClosing(vo);
		return vo.getClosingNo();
	}

	/**
	 * 결산작업을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlClosing(GlClosingVO vo) throws Exception {
		GlClosingVO saved = lock(vo);
		if (!GlClosingFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(GlClosingFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		GlClosingValidator.check(vo);
		glClosingDAO.updateGlClosing(vo);
	}

	/**
	 * 결산작업을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlClosing(GlClosingVO vo) throws Exception {
		GlClosingVO saved = lock(vo);
		if (!GlClosingFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + GlClosingFlow.RULE.stateName(saved.getStatCd()));
		}
		glClosingDAO.deleteGlClosing(vo);
	}

	/**
	 * 결산작업을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingVO
	 * @return 조회한 결산작업
	 * @exception Exception
	 */
	@Override
	public GlClosingVO selectGlClosing(GlClosingVO vo) throws Exception {
		GlClosingVO resultVO = glClosingDAO.selectGlClosing(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 결산작업 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlClosingList(CmmDefaultVO searchVO) throws Exception {
		return glClosingDAO.selectGlClosingList(searchVO);
	}

	/**
	 * 결산작업 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlClosingListTotCnt(CmmDefaultVO searchVO) {
		return glClosingDAO.selectGlClosingListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private GlClosingVO lock(GlClosingVO vo) throws Exception {
		GlClosingVO saved = glClosingProcMapper.selectForUpdate(vo.getClosingNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
