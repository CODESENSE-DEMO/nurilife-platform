package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmEventTrgtService;
import kr.co.nurilife.sfa.cm.service.CmEventTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmEventTrgtServiceImpl.java
 * @Description : 고객이벤트 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     최동욱         최초생성
 * @ 2018.04.09     정수진         CSR-2018-0466 개인정보 마스킹 적용
 * @ 2021.10.01     최동욱         CSR-2021-0771 권한 체크 추가
 * @ 2021.10.22     윤태식         CSR-2021-0798 금감원 지적사항 반영
 * @ 2024.01.22     김성훈         CSR-2024-0824 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmEventTrgtService")
public class CmEventTrgtServiceImpl extends EgovAbstractServiceImpl implements CmEventTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmEventTrgtServiceImpl.class);

	/** CmEventTrgtMapper */
	@Resource(name = "cmEventTrgtMapper")
	private CmEventTrgtMapper cmEventTrgtMapper;

	/**
	 * 고객이벤트 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmEventTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmEventTrgt(CmEventTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cmEventTrgtMapper.registCmEventTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 고객이벤트 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmEventTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmEventTrgt(CmEventTrgtVO vo) throws Exception {
		cmEventTrgtMapper.modifyCmEventTrgt(vo);
	}

	/**
	 * 고객이벤트 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmEventTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmEventTrgt(CmEventTrgtVO vo) throws Exception {
		cmEventTrgtMapper.removeCmEventTrgt(vo);
	}

	/**
	 * 고객이벤트 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmEventTrgtVO
	 * @return 조회한 고객이벤트 처리대상
	 * @exception Exception
	 */
	@Override
	public CmEventTrgtVO retrieveCmEventTrgt(CmEventTrgtVO vo) throws Exception {
		CmEventTrgtVO resultVO = cmEventTrgtMapper.retrieveCmEventTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객이벤트 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmEventTrgtList(CmmDefaultVO searchVO) throws Exception {
		return cmEventTrgtMapper.retrieveCmEventTrgtList(searchVO);
	}

	/**
	 * 고객이벤트 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmEventTrgtListCnt(CmmDefaultVO searchVO) {
		return cmEventTrgtMapper.retrieveCmEventTrgtListCnt(searchVO);
	}

}
