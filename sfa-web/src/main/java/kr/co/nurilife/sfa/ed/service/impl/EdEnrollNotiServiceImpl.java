package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdEnrollNotiService;
import kr.co.nurilife.sfa.ed.service.EdEnrollNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : EdEnrollNotiServiceImpl.java
 * @Description : 수강신청 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     황보람         최초생성
 * @ 2022.11.08     신미경         CSR-2022-0830 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edEnrollNotiService")
public class EdEnrollNotiServiceImpl extends EgovAbstractServiceImpl implements EdEnrollNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdEnrollNotiServiceImpl.class);

	/** EdEnrollNotiMapper */
	@Resource(name = "edEnrollNotiMapper")
	private EdEnrollNotiMapper edEnrollNotiMapper;

	/**
	 * 수강신청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdEnrollNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registEdEnrollNoti(EdEnrollNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		edEnrollNotiMapper.registEdEnrollNoti(vo);
		return vo.getEnrollNo();
	}

	/**
	 * 수강신청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdEnrollNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyEdEnrollNoti(EdEnrollNotiVO vo) throws Exception {
		edEnrollNotiMapper.modifyEdEnrollNoti(vo);
	}

	/**
	 * 수강신청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdEnrollNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeEdEnrollNoti(EdEnrollNotiVO vo) throws Exception {
		edEnrollNotiMapper.removeEdEnrollNoti(vo);
	}

	/**
	 * 수강신청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdEnrollNotiVO
	 * @return 조회한 수강신청 통지
	 * @exception Exception
	 */
	@Override
	public EdEnrollNotiVO retrieveEdEnrollNoti(EdEnrollNotiVO vo) throws Exception {
		EdEnrollNotiVO resultVO = edEnrollNotiMapper.retrieveEdEnrollNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수강신청 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수강신청 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveEdEnrollNotiList(CmmDefaultVO searchVO) throws Exception {
		return edEnrollNotiMapper.retrieveEdEnrollNotiList(searchVO);
	}

	/**
	 * 수강신청 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수강신청 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveEdEnrollNotiListCnt(CmmDefaultVO searchVO) {
		return edEnrollNotiMapper.retrieveEdEnrollNotiListCnt(searchVO);
	}

}
