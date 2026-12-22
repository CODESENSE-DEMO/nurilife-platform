package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmContTransferHistService;
import kr.co.nurilife.sfa.rm.service.RmContTransferHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RmContTransferHistServiceImpl.java
 * @Description : 계약이관 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     신미경         최초생성
 * @ 2018.12.04     윤태식         CSR-2018-0562 페이징 오류 수정
 * @ 2023.03.26     이정민         CSR-2023-0738 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmContTransferHistService")
public class RmContTransferHistServiceImpl extends EgovAbstractServiceImpl implements RmContTransferHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmContTransferHistServiceImpl.class);

	/** RmContTransferHistMapper */
	@Resource(name = "rmContTransferHistMapper")
	private RmContTransferHistMapper rmContTransferHistMapper;

	/**
	 * 계약이관 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmContTransferHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmContTransferHist(RmContTransferHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rmContTransferHistMapper.registRmContTransferHist(vo);
		return vo.getContTransferNo();
	}

	/**
	 * 계약이관 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmContTransferHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmContTransferHist(RmContTransferHistVO vo) throws Exception {
		rmContTransferHistMapper.modifyRmContTransferHist(vo);
	}

	/**
	 * 계약이관 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmContTransferHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmContTransferHist(RmContTransferHistVO vo) throws Exception {
		rmContTransferHistMapper.removeRmContTransferHist(vo);
	}

	/**
	 * 계약이관 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferHistVO
	 * @return 조회한 계약이관 변경이력
	 * @exception Exception
	 */
	@Override
	public RmContTransferHistVO retrieveRmContTransferHist(RmContTransferHistVO vo) throws Exception {
		RmContTransferHistVO resultVO = rmContTransferHistMapper.retrieveRmContTransferHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약이관 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmContTransferHistList(CmmDefaultVO searchVO) throws Exception {
		return rmContTransferHistMapper.retrieveRmContTransferHistList(searchVO);
	}

	/**
	 * 계약이관 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmContTransferHistListCnt(CmmDefaultVO searchVO) {
		return rmContTransferHistMapper.retrieveRmContTransferHistListCnt(searchVO);
	}

}
