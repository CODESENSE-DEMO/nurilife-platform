package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdCourseTrgtService;
import kr.co.nurilife.sfa.ed.service.EdCourseTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : EdCourseTrgtServiceImpl.java
 * @Description : 교육과정 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     임재현         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edCourseTrgtService")
public class EdCourseTrgtServiceImpl extends EgovAbstractServiceImpl implements EdCourseTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdCourseTrgtServiceImpl.class);

	/** EdCourseTrgtMapper */
	@Resource(name = "edCourseTrgtMapper")
	private EdCourseTrgtMapper edCourseTrgtMapper;

	/**
	 * 교육과정 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdCourseTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registEdCourseTrgt(EdCourseTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		edCourseTrgtMapper.registEdCourseTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 교육과정 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdCourseTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyEdCourseTrgt(EdCourseTrgtVO vo) throws Exception {
		edCourseTrgtMapper.modifyEdCourseTrgt(vo);
	}

	/**
	 * 교육과정 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdCourseTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeEdCourseTrgt(EdCourseTrgtVO vo) throws Exception {
		edCourseTrgtMapper.removeEdCourseTrgt(vo);
	}

	/**
	 * 교육과정 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdCourseTrgtVO
	 * @return 조회한 교육과정 처리대상
	 * @exception Exception
	 */
	@Override
	public EdCourseTrgtVO retrieveEdCourseTrgt(EdCourseTrgtVO vo) throws Exception {
		EdCourseTrgtVO resultVO = edCourseTrgtMapper.retrieveEdCourseTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 교육과정 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveEdCourseTrgtList(CmmDefaultVO searchVO) throws Exception {
		return edCourseTrgtMapper.retrieveEdCourseTrgtList(searchVO);
	}

	/**
	 * 교육과정 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveEdCourseTrgtListCnt(CmmDefaultVO searchVO) {
		return edCourseTrgtMapper.retrieveEdCourseTrgtListCnt(searchVO);
	}

}
