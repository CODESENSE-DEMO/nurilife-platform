package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmEventNotiService;
import kr.co.nurilife.sfa.cm.service.CmEventNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmEventNotiServiceImpl.java
 * @Description : 고객이벤트 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     박지영         최초생성
 * @ 2016.08.02     오지은         CSR-2016-0670 상품 개정 반영
 * @ 2018.05.14     임재현         CSR-2018-0457 신규 상품 대응
 * @ 2019.07.22     김성훈         CSR-2019-0287 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmEventNotiService")
public class CmEventNotiServiceImpl extends EgovAbstractServiceImpl implements CmEventNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmEventNotiServiceImpl.class);

	/** CmEventNotiMapper */
	@Resource(name = "cmEventNotiMapper")
	private CmEventNotiMapper cmEventNotiMapper;

	/**
	 * 고객이벤트 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmEventNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmEventNoti(CmEventNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cmEventNotiMapper.registCmEventNoti(vo);
		return vo.getEventNo();
	}

	/**
	 * 고객이벤트 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmEventNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmEventNoti(CmEventNotiVO vo) throws Exception {
		cmEventNotiMapper.modifyCmEventNoti(vo);
	}

	/**
	 * 고객이벤트 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmEventNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmEventNoti(CmEventNotiVO vo) throws Exception {
		cmEventNotiMapper.removeCmEventNoti(vo);
	}

	/**
	 * 고객이벤트 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmEventNotiVO
	 * @return 조회한 고객이벤트 통지
	 * @exception Exception
	 */
	@Override
	public CmEventNotiVO retrieveCmEventNoti(CmEventNotiVO vo) throws Exception {
		CmEventNotiVO resultVO = cmEventNotiMapper.retrieveCmEventNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객이벤트 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmEventNotiList(CmmDefaultVO searchVO) throws Exception {
		return cmEventNotiMapper.retrieveCmEventNotiList(searchVO);
	}

	/**
	 * 고객이벤트 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmEventNotiListCnt(CmmDefaultVO searchVO) {
		return cmEventNotiMapper.retrieveCmEventNotiListCnt(searchVO);
	}

}
