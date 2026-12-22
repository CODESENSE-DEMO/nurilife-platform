package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdCourseHistService;
import kr.co.nurilife.sfa.ed.service.EdCourseHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : EdCourseHistServiceImpl.java
 * @Description : 교육과정 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     서준호         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edCourseHistService")
public class EdCourseHistServiceImpl extends EgovAbstractServiceImpl implements EdCourseHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdCourseHistServiceImpl.class);

	/** EdCourseHistMapper */
	@Resource(name = "edCourseHistMapper")
	private EdCourseHistMapper edCourseHistMapper;

	/**
	 * 교육과정 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdCourseHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registEdCourseHist(EdCourseHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		edCourseHistMapper.registEdCourseHist(vo);
		return vo.getCourseNo();
	}

	/**
	 * 교육과정 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdCourseHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyEdCourseHist(EdCourseHistVO vo) throws Exception {
		edCourseHistMapper.modifyEdCourseHist(vo);
	}

	/**
	 * 교육과정 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdCourseHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeEdCourseHist(EdCourseHistVO vo) throws Exception {
		edCourseHistMapper.removeEdCourseHist(vo);
	}

	/**
	 * 교육과정 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdCourseHistVO
	 * @return 조회한 교육과정 변경이력
	 * @exception Exception
	 */
	@Override
	public EdCourseHistVO retrieveEdCourseHist(EdCourseHistVO vo) throws Exception {
		EdCourseHistVO resultVO = edCourseHistMapper.retrieveEdCourseHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 교육과정 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveEdCourseHistList(CmmDefaultVO searchVO) throws Exception {
		return edCourseHistMapper.retrieveEdCourseHistList(searchVO);
	}

	/**
	 * 교육과정 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveEdCourseHistListCnt(CmmDefaultVO searchVO) {
		return edCourseHistMapper.retrieveEdCourseHistListCnt(searchVO);
	}

}
