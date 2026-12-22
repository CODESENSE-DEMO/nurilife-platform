package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdCourseService;
import kr.co.nurilife.sfa.ed.service.EdCourseVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.ed.service.EdCourseFlow;
import kr.co.nurilife.sfa.ed.service.EdCourseValidator;

/**
 * @Class Name : EdCourseServiceImpl.java
 * @Description : 교육과정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     박지영         최초생성
 * @ 2024.07.22     오지은         CSR-2024-0101 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edCourseService")
public class EdCourseServiceImpl extends EgovAbstractServiceImpl implements EdCourseService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdCourseServiceImpl.class);

	/** EdCourseMapper */
	@Resource(name = "edCourseMapper")
	private EdCourseMapper edCourseMapper;

	@Resource(name = "edCourseProcMapper")
	private EdCourseProcMapper edCourseProcMapper;

	/**
	 * 교육과정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdCourseVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registEdCourse(EdCourseVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(EdCourseFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		EdCourseValidator.check(vo);
		edCourseMapper.registEdCourse(vo);
		return vo.getCourseNo();
	}

	/**
	 * 교육과정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdCourseVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyEdCourse(EdCourseVO vo) throws Exception {
		EdCourseVO saved = lock(vo);
		if (!EdCourseFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(EdCourseFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		EdCourseValidator.check(vo);
		edCourseMapper.modifyEdCourse(vo);
	}

	/**
	 * 교육과정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdCourseVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeEdCourse(EdCourseVO vo) throws Exception {
		EdCourseVO saved = lock(vo);
		if (!EdCourseFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + EdCourseFlow.RULE.stateName(saved.getStatCd()));
		}
		edCourseMapper.removeEdCourse(vo);
	}

	/**
	 * 교육과정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdCourseVO
	 * @return 조회한 교육과정
	 * @exception Exception
	 */
	@Override
	public EdCourseVO retrieveEdCourse(EdCourseVO vo) throws Exception {
		EdCourseVO resultVO = edCourseMapper.retrieveEdCourse(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 교육과정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveEdCourseList(CmmDefaultVO searchVO) throws Exception {
		return edCourseMapper.retrieveEdCourseList(searchVO);
	}

	/**
	 * 교육과정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveEdCourseListCnt(CmmDefaultVO searchVO) {
		return edCourseMapper.retrieveEdCourseListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private EdCourseVO lock(EdCourseVO vo) throws Exception {
		EdCourseVO saved = edCourseProcMapper.selectForUpdate(vo.getCourseNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
