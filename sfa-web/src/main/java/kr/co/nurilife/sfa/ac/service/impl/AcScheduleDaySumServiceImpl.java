package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcScheduleDaySumService;
import kr.co.nurilife.sfa.ac.service.AcScheduleDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcScheduleDaySumServiceImpl.java
 * @Description : 영업일정 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     최동욱         최초생성
 * @ 2019.11.05     서준호         CSR-2019-0161 성능 개선(인덱스 힌트 추가)
 * @ 2023.09.21     오지은         CSR-2023-0692 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acScheduleDaySumService")
public class AcScheduleDaySumServiceImpl extends EgovAbstractServiceImpl implements AcScheduleDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcScheduleDaySumServiceImpl.class);

	/** AcScheduleDaySumMapper */
	@Resource(name = "acScheduleDaySumMapper")
	private AcScheduleDaySumMapper acScheduleDaySumMapper;

	/**
	 * 영업일정 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcScheduleDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcScheduleDaySum(AcScheduleDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acScheduleDaySumMapper.registAcScheduleDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 영업일정 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcScheduleDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcScheduleDaySum(AcScheduleDaySumVO vo) throws Exception {
		acScheduleDaySumMapper.modifyAcScheduleDaySum(vo);
	}

	/**
	 * 영업일정 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcScheduleDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcScheduleDaySum(AcScheduleDaySumVO vo) throws Exception {
		acScheduleDaySumMapper.removeAcScheduleDaySum(vo);
	}

	/**
	 * 영업일정 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcScheduleDaySumVO
	 * @return 조회한 영업일정 일집계
	 * @exception Exception
	 */
	@Override
	public AcScheduleDaySumVO retrieveAcScheduleDaySum(AcScheduleDaySumVO vo) throws Exception {
		AcScheduleDaySumVO resultVO = acScheduleDaySumMapper.retrieveAcScheduleDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 영업일정 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcScheduleDaySumList(CmmDefaultVO searchVO) throws Exception {
		return acScheduleDaySumMapper.retrieveAcScheduleDaySumList(searchVO);
	}

	/**
	 * 영업일정 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcScheduleDaySumListCnt(CmmDefaultVO searchVO) {
		return acScheduleDaySumMapper.retrieveAcScheduleDaySumListCnt(searchVO);
	}

}
