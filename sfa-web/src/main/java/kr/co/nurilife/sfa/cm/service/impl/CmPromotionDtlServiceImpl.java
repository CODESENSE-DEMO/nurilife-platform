package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmPromotionDtlService;
import kr.co.nurilife.sfa.cm.service.CmPromotionDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmPromotionDtlServiceImpl.java
 * @Description : 시책 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     박지영         최초생성
 * @ 2018.01.23     정수진         CSR-2018-0171 운영 오류 수정
 * @ 2021.09.19     윤태식         CSR-2021-0682 신규 상품 대응
 * @ 2023.07.05     한승우         CSR-2023-0167 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmPromotionDtlService")
public class CmPromotionDtlServiceImpl extends EgovAbstractServiceImpl implements CmPromotionDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmPromotionDtlServiceImpl.class);

	/** CmPromotionDtlMapper */
	@Resource(name = "cmPromotionDtlMapper")
	private CmPromotionDtlMapper cmPromotionDtlMapper;

	/**
	 * 시책 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmPromotionDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmPromotionDtl(CmPromotionDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cmPromotionDtlMapper.registCmPromotionDtl(vo);
		return vo.getPromoNo();
	}

	/**
	 * 시책 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmPromotionDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmPromotionDtl(CmPromotionDtlVO vo) throws Exception {
		cmPromotionDtlMapper.modifyCmPromotionDtl(vo);
	}

	/**
	 * 시책 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmPromotionDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmPromotionDtl(CmPromotionDtlVO vo) throws Exception {
		cmPromotionDtlMapper.removeCmPromotionDtl(vo);
	}

	/**
	 * 시책 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionDtlVO
	 * @return 조회한 시책 상세
	 * @exception Exception
	 */
	@Override
	public CmPromotionDtlVO retrieveCmPromotionDtl(CmPromotionDtlVO vo) throws Exception {
		CmPromotionDtlVO resultVO = cmPromotionDtlMapper.retrieveCmPromotionDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 시책 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmPromotionDtlList(CmmDefaultVO searchVO) throws Exception {
		return cmPromotionDtlMapper.retrieveCmPromotionDtlList(searchVO);
	}

	/**
	 * 시책 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 상세 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmPromotionDtlListCnt(CmmDefaultVO searchVO) {
		return cmPromotionDtlMapper.retrieveCmPromotionDtlListCnt(searchVO);
	}

}
