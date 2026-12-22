package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdCourseDtlService;
import kr.co.nurilife.sfa.ed.service.EdCourseDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : EdCourseDtlServiceImpl.java
 * @Description : 교육과정 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     황보람         최초생성
 * @ 2016.02.10     신미경         CSR-2016-0212 검색조건 기본값 변경
 * @ 2020.05.05     김성훈         CSR-2020-0564 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edCourseDtlService")
public class EdCourseDtlServiceImpl extends EgovAbstractServiceImpl implements EdCourseDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdCourseDtlServiceImpl.class);

	/** EdCourseDtlMapper */
	@Resource(name = "edCourseDtlMapper")
	private EdCourseDtlMapper edCourseDtlMapper;

	/**
	 * 교육과정 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdCourseDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registEdCourseDtl(EdCourseDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		edCourseDtlMapper.registEdCourseDtl(vo);
		return vo.getCourseNo();
	}

	/**
	 * 교육과정 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdCourseDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyEdCourseDtl(EdCourseDtlVO vo) throws Exception {
		edCourseDtlMapper.modifyEdCourseDtl(vo);
	}

	/**
	 * 교육과정 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdCourseDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeEdCourseDtl(EdCourseDtlVO vo) throws Exception {
		edCourseDtlMapper.removeEdCourseDtl(vo);
	}

	/**
	 * 교육과정 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdCourseDtlVO
	 * @return 조회한 교육과정 상세
	 * @exception Exception
	 */
	@Override
	public EdCourseDtlVO retrieveEdCourseDtl(EdCourseDtlVO vo) throws Exception {
		EdCourseDtlVO resultVO = edCourseDtlMapper.retrieveEdCourseDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 교육과정 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveEdCourseDtlList(CmmDefaultVO searchVO) throws Exception {
		return edCourseDtlMapper.retrieveEdCourseDtlList(searchVO);
	}

	/**
	 * 교육과정 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 상세 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveEdCourseDtlListCnt(CmmDefaultVO searchVO) {
		return edCourseDtlMapper.retrieveEdCourseDtlListCnt(searchVO);
	}

}
