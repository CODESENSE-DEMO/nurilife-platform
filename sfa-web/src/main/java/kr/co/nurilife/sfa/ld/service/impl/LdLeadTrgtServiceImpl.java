package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdLeadTrgtService;
import kr.co.nurilife.sfa.ld.service.LdLeadTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : LdLeadTrgtServiceImpl.java
 * @Description : 가망고객 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     서준호         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldLeadTrgtService")
public class LdLeadTrgtServiceImpl extends EgovAbstractServiceImpl implements LdLeadTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdLeadTrgtServiceImpl.class);

	/** LdLeadTrgtMapper */
	@Resource(name = "ldLeadTrgtMapper")
	private LdLeadTrgtMapper ldLeadTrgtMapper;

	/**
	 * 가망고객 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdLeadTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdLeadTrgt(LdLeadTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ldLeadTrgtMapper.registLdLeadTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 가망고객 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdLeadTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdLeadTrgt(LdLeadTrgtVO vo) throws Exception {
		ldLeadTrgtMapper.modifyLdLeadTrgt(vo);
	}

	/**
	 * 가망고객 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdLeadTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdLeadTrgt(LdLeadTrgtVO vo) throws Exception {
		ldLeadTrgtMapper.removeLdLeadTrgt(vo);
	}

	/**
	 * 가망고객 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdLeadTrgtVO
	 * @return 조회한 가망고객 처리대상
	 * @exception Exception
	 */
	@Override
	public LdLeadTrgtVO retrieveLdLeadTrgt(LdLeadTrgtVO vo) throws Exception {
		LdLeadTrgtVO resultVO = ldLeadTrgtMapper.retrieveLdLeadTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가망고객 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdLeadTrgtList(CmmDefaultVO searchVO) throws Exception {
		return ldLeadTrgtMapper.retrieveLdLeadTrgtList(searchVO);
	}

	/**
	 * 가망고객 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdLeadTrgtListCnt(CmmDefaultVO searchVO) {
		return ldLeadTrgtMapper.retrieveLdLeadTrgtListCnt(searchVO);
	}

}
