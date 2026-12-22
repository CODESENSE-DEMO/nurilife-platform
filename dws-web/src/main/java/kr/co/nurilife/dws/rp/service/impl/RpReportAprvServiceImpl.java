package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpReportAprvService;
import kr.co.nurilife.dws.rp.service.RpReportAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RpReportAprvServiceImpl.java
 * @Description : 정형보고서 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     한승우         최초생성
 * @ 2019.12.16     조은비         CSR-2019-0250 페이징 오류 수정
 * @ 2021.03.05     한승우         CSR-2021-0182 불필요 로그 정리
 * @ 2024.11.22     서준호         CSR-2024-0486 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpReportAprvService")
public class RpReportAprvServiceImpl extends EgovAbstractServiceImpl implements RpReportAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpReportAprvServiceImpl.class);

	/** RpReportAprvMapper */
	@Resource(name = "rpReportAprvMapper")
	private RpReportAprvMapper rpReportAprvMapper;

	/**
	 * 정형보고서 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpReportAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpReportAprv(RpReportAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rpReportAprvMapper.registRpReportAprv(vo);
		return vo.getReportNo();
	}

	/**
	 * 정형보고서 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpReportAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpReportAprv(RpReportAprvVO vo) throws Exception {
		rpReportAprvMapper.modifyRpReportAprv(vo);
	}

	/**
	 * 정형보고서 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpReportAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpReportAprv(RpReportAprvVO vo) throws Exception {
		rpReportAprvMapper.removeRpReportAprv(vo);
	}

	/**
	 * 정형보고서 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpReportAprvVO
	 * @return 조회한 정형보고서 결재
	 * @exception Exception
	 */
	@Override
	public RpReportAprvVO retrieveRpReportAprv(RpReportAprvVO vo) throws Exception {
		RpReportAprvVO resultVO = rpReportAprvMapper.retrieveRpReportAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 정형보고서 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpReportAprvList(CmmDefaultVO searchVO) throws Exception {
		return rpReportAprvMapper.retrieveRpReportAprvList(searchVO);
	}

	/**
	 * 정형보고서 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpReportAprvListCnt(CmmDefaultVO searchVO) {
		return rpReportAprvMapper.retrieveRpReportAprvListCnt(searchVO);
	}

}
