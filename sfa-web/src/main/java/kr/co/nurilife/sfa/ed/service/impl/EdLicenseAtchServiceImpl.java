package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdLicenseAtchService;
import kr.co.nurilife.sfa.ed.service.EdLicenseAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : EdLicenseAtchServiceImpl.java
 * @Description : 판매자격 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     강민호         최초생성
 * @ 2018.05.09     정수진         CSR-2018-0825 권한 체크 추가
 * @ 2019.11.05     이정민         CSR-2019-0013 예외처리 보완
 * @ 2021.09.16     장혜린         CSR-2021-0597 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edLicenseAtchService")
public class EdLicenseAtchServiceImpl extends EgovAbstractServiceImpl implements EdLicenseAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdLicenseAtchServiceImpl.class);

	/** EdLicenseAtchMapper */
	@Resource(name = "edLicenseAtchMapper")
	private EdLicenseAtchMapper edLicenseAtchMapper;

	/**
	 * 판매자격 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdLicenseAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registEdLicenseAtch(EdLicenseAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		edLicenseAtchMapper.registEdLicenseAtch(vo);
		return vo.getLicenseNo();
	}

	/**
	 * 판매자격 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdLicenseAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyEdLicenseAtch(EdLicenseAtchVO vo) throws Exception {
		edLicenseAtchMapper.modifyEdLicenseAtch(vo);
	}

	/**
	 * 판매자격 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdLicenseAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeEdLicenseAtch(EdLicenseAtchVO vo) throws Exception {
		edLicenseAtchMapper.removeEdLicenseAtch(vo);
	}

	/**
	 * 판매자격 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdLicenseAtchVO
	 * @return 조회한 판매자격 첨부
	 * @exception Exception
	 */
	@Override
	public EdLicenseAtchVO retrieveEdLicenseAtch(EdLicenseAtchVO vo) throws Exception {
		EdLicenseAtchVO resultVO = edLicenseAtchMapper.retrieveEdLicenseAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 판매자격 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveEdLicenseAtchList(CmmDefaultVO searchVO) throws Exception {
		return edLicenseAtchMapper.retrieveEdLicenseAtchList(searchVO);
	}

	/**
	 * 판매자격 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveEdLicenseAtchListCnt(CmmDefaultVO searchVO) {
		return edLicenseAtchMapper.retrieveEdLicenseAtchListCnt(searchVO);
	}

}
