package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdLicenseHistService;
import kr.co.nurilife.sfa.ed.service.EdLicenseHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : EdLicenseHistServiceImpl.java
 * @Description : 판매자격 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     박지영         최초생성
 * @ 2016.05.01     서준호         CSR-2016-0044 검색조건 기본값 변경
 * @ 2022.09.04     임재현         CSR-2022-0523 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edLicenseHistService")
public class EdLicenseHistServiceImpl extends EgovAbstractServiceImpl implements EdLicenseHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdLicenseHistServiceImpl.class);

	/** EdLicenseHistMapper */
	@Resource(name = "edLicenseHistMapper")
	private EdLicenseHistMapper edLicenseHistMapper;

	/**
	 * 판매자격 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdLicenseHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registEdLicenseHist(EdLicenseHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		edLicenseHistMapper.registEdLicenseHist(vo);
		return vo.getLicenseNo();
	}

	/**
	 * 판매자격 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdLicenseHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyEdLicenseHist(EdLicenseHistVO vo) throws Exception {
		edLicenseHistMapper.modifyEdLicenseHist(vo);
	}

	/**
	 * 판매자격 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdLicenseHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeEdLicenseHist(EdLicenseHistVO vo) throws Exception {
		edLicenseHistMapper.removeEdLicenseHist(vo);
	}

	/**
	 * 판매자격 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdLicenseHistVO
	 * @return 조회한 판매자격 변경이력
	 * @exception Exception
	 */
	@Override
	public EdLicenseHistVO retrieveEdLicenseHist(EdLicenseHistVO vo) throws Exception {
		EdLicenseHistVO resultVO = edLicenseHistMapper.retrieveEdLicenseHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 판매자격 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveEdLicenseHistList(CmmDefaultVO searchVO) throws Exception {
		return edLicenseHistMapper.retrieveEdLicenseHistList(searchVO);
	}

	/**
	 * 판매자격 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveEdLicenseHistListCnt(CmmDefaultVO searchVO) {
		return edLicenseHistMapper.retrieveEdLicenseHistListCnt(searchVO);
	}

}
