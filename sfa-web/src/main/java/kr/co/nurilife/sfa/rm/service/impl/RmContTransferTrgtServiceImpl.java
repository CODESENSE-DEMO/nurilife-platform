package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmContTransferTrgtService;
import kr.co.nurilife.sfa.rm.service.RmContTransferTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RmContTransferTrgtServiceImpl.java
 * @Description : 계약이관 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     임재현         최초생성
 * @ 2020.09.13     황보람         CSR-2020-0601 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmContTransferTrgtService")
public class RmContTransferTrgtServiceImpl extends EgovAbstractServiceImpl implements RmContTransferTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmContTransferTrgtServiceImpl.class);

	/** RmContTransferTrgtMapper */
	@Resource(name = "rmContTransferTrgtMapper")
	private RmContTransferTrgtMapper rmContTransferTrgtMapper;

	/**
	 * 계약이관 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmContTransferTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmContTransferTrgt(RmContTransferTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rmContTransferTrgtMapper.registRmContTransferTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 계약이관 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmContTransferTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmContTransferTrgt(RmContTransferTrgtVO vo) throws Exception {
		rmContTransferTrgtMapper.modifyRmContTransferTrgt(vo);
	}

	/**
	 * 계약이관 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmContTransferTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmContTransferTrgt(RmContTransferTrgtVO vo) throws Exception {
		rmContTransferTrgtMapper.removeRmContTransferTrgt(vo);
	}

	/**
	 * 계약이관 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferTrgtVO
	 * @return 조회한 계약이관 처리대상
	 * @exception Exception
	 */
	@Override
	public RmContTransferTrgtVO retrieveRmContTransferTrgt(RmContTransferTrgtVO vo) throws Exception {
		RmContTransferTrgtVO resultVO = rmContTransferTrgtMapper.retrieveRmContTransferTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약이관 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmContTransferTrgtList(CmmDefaultVO searchVO) throws Exception {
		return rmContTransferTrgtMapper.retrieveRmContTransferTrgtList(searchVO);
	}

	/**
	 * 계약이관 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmContTransferTrgtListCnt(CmmDefaultVO searchVO) {
		return rmContTransferTrgtMapper.retrieveRmContTransferTrgtListCnt(searchVO);
	}

}
