package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdCourseAtchService;
import kr.co.nurilife.sfa.ed.service.EdCourseAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : EdCourseAtchServiceImpl.java
 * @Description : 교육과정 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     윤태식         최초생성
 * @ 2018.09.14     최동욱         CSR-2018-0055 운영 오류 수정
 * @ 2019.10.18     윤태식         CSR-2019-0703 조회조건 추가
 * @ 2020.04.08     신미경         CSR-2020-0463 권한 체크 추가
 * @ 2023.01.25     최동욱         CSR-2023-0050 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edCourseAtchService")
public class EdCourseAtchServiceImpl extends EgovAbstractServiceImpl implements EdCourseAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdCourseAtchServiceImpl.class);

	/** EdCourseAtchMapper */
	@Resource(name = "edCourseAtchMapper")
	private EdCourseAtchMapper edCourseAtchMapper;

	/**
	 * 교육과정 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdCourseAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registEdCourseAtch(EdCourseAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		edCourseAtchMapper.registEdCourseAtch(vo);
		return vo.getCourseNo();
	}

	/**
	 * 교육과정 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdCourseAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyEdCourseAtch(EdCourseAtchVO vo) throws Exception {
		edCourseAtchMapper.modifyEdCourseAtch(vo);
	}

	/**
	 * 교육과정 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdCourseAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeEdCourseAtch(EdCourseAtchVO vo) throws Exception {
		edCourseAtchMapper.removeEdCourseAtch(vo);
	}

	/**
	 * 교육과정 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdCourseAtchVO
	 * @return 조회한 교육과정 첨부
	 * @exception Exception
	 */
	@Override
	public EdCourseAtchVO retrieveEdCourseAtch(EdCourseAtchVO vo) throws Exception {
		EdCourseAtchVO resultVO = edCourseAtchMapper.retrieveEdCourseAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 교육과정 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveEdCourseAtchList(CmmDefaultVO searchVO) throws Exception {
		return edCourseAtchMapper.retrieveEdCourseAtchList(searchVO);
	}

	/**
	 * 교육과정 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveEdCourseAtchListCnt(CmmDefaultVO searchVO) {
		return edCourseAtchMapper.retrieveEdCourseAtchListCnt(searchVO);
	}

}
