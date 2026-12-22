package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmEventHistService;
import kr.co.nurilife.sfa.cm.service.CmEventHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmEventHistServiceImpl.java
 * @Description : 고객이벤트 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     최동욱         최초생성
 * @ 2023.05.09     박지영         CSR-2023-0572 검색조건 기본값 변경
 * @ 2023.11.22     정수진         CSR-2023-0506 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmEventHistService")
public class CmEventHistServiceImpl extends EgovAbstractServiceImpl implements CmEventHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmEventHistServiceImpl.class);

	/** CmEventHistMapper */
	@Resource(name = "cmEventHistMapper")
	private CmEventHistMapper cmEventHistMapper;

	/**
	 * 고객이벤트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmEventHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmEventHist(CmEventHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cmEventHistMapper.registCmEventHist(vo);
		return vo.getEventNo();
	}

	/**
	 * 고객이벤트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmEventHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmEventHist(CmEventHistVO vo) throws Exception {
		cmEventHistMapper.modifyCmEventHist(vo);
	}

	/**
	 * 고객이벤트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmEventHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmEventHist(CmEventHistVO vo) throws Exception {
		cmEventHistMapper.removeCmEventHist(vo);
	}

	/**
	 * 고객이벤트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmEventHistVO
	 * @return 조회한 고객이벤트 변경이력
	 * @exception Exception
	 */
	@Override
	public CmEventHistVO retrieveCmEventHist(CmEventHistVO vo) throws Exception {
		CmEventHistVO resultVO = cmEventHistMapper.retrieveCmEventHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객이벤트 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmEventHistList(CmmDefaultVO searchVO) throws Exception {
		return cmEventHistMapper.retrieveCmEventHistList(searchVO);
	}

	/**
	 * 고객이벤트 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmEventHistListCnt(CmmDefaultVO searchVO) {
		return cmEventHistMapper.retrieveCmEventHistListCnt(searchVO);
	}

}
