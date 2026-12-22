package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdEnrollAtchService;
import kr.co.nurilife.sfa.ed.service.EdEnrollAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : EdEnrollAtchServiceImpl.java
 * @Description : 수강신청 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     임재현         최초생성
 * @ 2017.06.28     박지영         CSR-2017-0075 조회조건 추가
 * @ 2017.11.16     조은비         CSR-2017-0427 차세대 전환 대응
 * @ 2020.04.12     최동욱         CSR-2020-0528 정렬순서 변경
 * @ 2022.11.07     정수진         CSR-2022-0900 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edEnrollAtchService")
public class EdEnrollAtchServiceImpl extends EgovAbstractServiceImpl implements EdEnrollAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdEnrollAtchServiceImpl.class);

	/** EdEnrollAtchMapper */
	@Resource(name = "edEnrollAtchMapper")
	private EdEnrollAtchMapper edEnrollAtchMapper;

	/**
	 * 수강신청 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdEnrollAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registEdEnrollAtch(EdEnrollAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		edEnrollAtchMapper.registEdEnrollAtch(vo);
		return vo.getEnrollNo();
	}

	/**
	 * 수강신청 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdEnrollAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyEdEnrollAtch(EdEnrollAtchVO vo) throws Exception {
		edEnrollAtchMapper.modifyEdEnrollAtch(vo);
	}

	/**
	 * 수강신청 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdEnrollAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeEdEnrollAtch(EdEnrollAtchVO vo) throws Exception {
		edEnrollAtchMapper.removeEdEnrollAtch(vo);
	}

	/**
	 * 수강신청 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdEnrollAtchVO
	 * @return 조회한 수강신청 첨부
	 * @exception Exception
	 */
	@Override
	public EdEnrollAtchVO retrieveEdEnrollAtch(EdEnrollAtchVO vo) throws Exception {
		EdEnrollAtchVO resultVO = edEnrollAtchMapper.retrieveEdEnrollAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수강신청 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수강신청 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveEdEnrollAtchList(CmmDefaultVO searchVO) throws Exception {
		return edEnrollAtchMapper.retrieveEdEnrollAtchList(searchVO);
	}

	/**
	 * 수강신청 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수강신청 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveEdEnrollAtchListCnt(CmmDefaultVO searchVO) {
		return edEnrollAtchMapper.retrieveEdEnrollAtchListCnt(searchVO);
	}

}
