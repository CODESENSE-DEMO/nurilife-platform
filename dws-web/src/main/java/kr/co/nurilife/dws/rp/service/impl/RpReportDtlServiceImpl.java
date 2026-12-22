package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpReportDtlService;
import kr.co.nurilife.dws.rp.service.RpReportDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RpReportDtlServiceImpl.java
 * @Description : 정형보고서 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     신미경         최초생성
 * @ 2023.03.16     임재현         CSR-2023-0296 개인정보 마스킹 적용
 * @ 2023.08.15     권혁진         CSR-2023-0683 차세대 전환 대응
 * @ 2024.07.01     김성훈         CSR-2024-0398 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpReportDtlService")
public class RpReportDtlServiceImpl extends EgovAbstractServiceImpl implements RpReportDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpReportDtlServiceImpl.class);

	/** RpReportDtlMapper */
	@Resource(name = "rpReportDtlMapper")
	private RpReportDtlMapper rpReportDtlMapper;

	/**
	 * 정형보고서 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpReportDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpReportDtl(RpReportDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rpReportDtlMapper.registRpReportDtl(vo);
		return vo.getReportNo();
	}

	/**
	 * 정형보고서 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpReportDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpReportDtl(RpReportDtlVO vo) throws Exception {
		rpReportDtlMapper.modifyRpReportDtl(vo);
	}

	/**
	 * 정형보고서 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpReportDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpReportDtl(RpReportDtlVO vo) throws Exception {
		rpReportDtlMapper.removeRpReportDtl(vo);
	}

	/**
	 * 정형보고서 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpReportDtlVO
	 * @return 조회한 정형보고서 상세
	 * @exception Exception
	 */
	@Override
	public RpReportDtlVO retrieveRpReportDtl(RpReportDtlVO vo) throws Exception {
		RpReportDtlVO resultVO = rpReportDtlMapper.retrieveRpReportDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 정형보고서 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpReportDtlList(CmmDefaultVO searchVO) throws Exception {
		return rpReportDtlMapper.retrieveRpReportDtlList(searchVO);
	}

	/**
	 * 정형보고서 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 상세 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpReportDtlListCnt(CmmDefaultVO searchVO) {
		return rpReportDtlMapper.retrieveRpReportDtlListCnt(searchVO);
	}

}
