package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdLicenseNotiService;
import kr.co.nurilife.sfa.ed.service.EdLicenseNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : EdLicenseNotiServiceImpl.java
 * @Description : 판매자격 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     임재현         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edLicenseNotiService")
public class EdLicenseNotiServiceImpl extends EgovAbstractServiceImpl implements EdLicenseNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdLicenseNotiServiceImpl.class);

	/** EdLicenseNotiMapper */
	@Resource(name = "edLicenseNotiMapper")
	private EdLicenseNotiMapper edLicenseNotiMapper;

	/**
	 * 판매자격 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdLicenseNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registEdLicenseNoti(EdLicenseNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		edLicenseNotiMapper.registEdLicenseNoti(vo);
		return vo.getLicenseNo();
	}

	/**
	 * 판매자격 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdLicenseNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyEdLicenseNoti(EdLicenseNotiVO vo) throws Exception {
		edLicenseNotiMapper.modifyEdLicenseNoti(vo);
	}

	/**
	 * 판매자격 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdLicenseNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeEdLicenseNoti(EdLicenseNotiVO vo) throws Exception {
		edLicenseNotiMapper.removeEdLicenseNoti(vo);
	}

	/**
	 * 판매자격 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdLicenseNotiVO
	 * @return 조회한 판매자격 통지
	 * @exception Exception
	 */
	@Override
	public EdLicenseNotiVO retrieveEdLicenseNoti(EdLicenseNotiVO vo) throws Exception {
		EdLicenseNotiVO resultVO = edLicenseNotiMapper.retrieveEdLicenseNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 판매자격 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveEdLicenseNotiList(CmmDefaultVO searchVO) throws Exception {
		return edLicenseNotiMapper.retrieveEdLicenseNotiList(searchVO);
	}

	/**
	 * 판매자격 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveEdLicenseNotiListCnt(CmmDefaultVO searchVO) {
		return edLicenseNotiMapper.retrieveEdLicenseNotiListCnt(searchVO);
	}

}
