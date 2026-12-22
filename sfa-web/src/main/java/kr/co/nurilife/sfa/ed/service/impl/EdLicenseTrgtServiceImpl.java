package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdLicenseTrgtService;
import kr.co.nurilife.sfa.ed.service.EdLicenseTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : EdLicenseTrgtServiceImpl.java
 * @Description : 판매자격 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.07     서준호         최초생성
 * @ 2023.10.26     정수진         CSR-2023-0580 신규 상품 대응
 * @ 2024.10.20     강민호         CSR-2024-0841 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edLicenseTrgtService")
public class EdLicenseTrgtServiceImpl extends EgovAbstractServiceImpl implements EdLicenseTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdLicenseTrgtServiceImpl.class);

	/** EdLicenseTrgtMapper */
	@Resource(name = "edLicenseTrgtMapper")
	private EdLicenseTrgtMapper edLicenseTrgtMapper;

	/**
	 * 판매자격 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdLicenseTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registEdLicenseTrgt(EdLicenseTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		edLicenseTrgtMapper.registEdLicenseTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 판매자격 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdLicenseTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyEdLicenseTrgt(EdLicenseTrgtVO vo) throws Exception {
		edLicenseTrgtMapper.modifyEdLicenseTrgt(vo);
	}

	/**
	 * 판매자격 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdLicenseTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeEdLicenseTrgt(EdLicenseTrgtVO vo) throws Exception {
		edLicenseTrgtMapper.removeEdLicenseTrgt(vo);
	}

	/**
	 * 판매자격 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdLicenseTrgtVO
	 * @return 조회한 판매자격 처리대상
	 * @exception Exception
	 */
	@Override
	public EdLicenseTrgtVO retrieveEdLicenseTrgt(EdLicenseTrgtVO vo) throws Exception {
		EdLicenseTrgtVO resultVO = edLicenseTrgtMapper.retrieveEdLicenseTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 판매자격 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveEdLicenseTrgtList(CmmDefaultVO searchVO) throws Exception {
		return edLicenseTrgtMapper.retrieveEdLicenseTrgtList(searchVO);
	}

	/**
	 * 판매자격 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveEdLicenseTrgtListCnt(CmmDefaultVO searchVO) {
		return edLicenseTrgtMapper.retrieveEdLicenseTrgtListCnt(searchVO);
	}

}
