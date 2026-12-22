package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfTargetAprvService;
import kr.co.nurilife.sfa.pf.service.PfTargetAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfTargetAprvServiceImpl.java
 * @Description : 영업목표 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     임재현         최초생성
 * @ 2020.01.11     강민호         CSR-2020-0145 차세대 전환 대응
 * @ 2021.02.14     최동욱         CSR-2021-0878 화면 항목 변경
 * @ 2021.05.05     황보람         CSR-2021-0218 화면 항목 변경
 * @ 2022.11.27     김성훈         CSR-2022-0644 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfTargetAprvService")
public class PfTargetAprvServiceImpl extends EgovAbstractServiceImpl implements PfTargetAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfTargetAprvServiceImpl.class);

	/** PfTargetAprvMapper */
	@Resource(name = "pfTargetAprvMapper")
	private PfTargetAprvMapper pfTargetAprvMapper;

	/**
	 * 영업목표 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfTargetAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfTargetAprv(PfTargetAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfTargetAprvMapper.registPfTargetAprv(vo);
		return vo.getTargetNo();
	}

	/**
	 * 영업목표 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfTargetAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfTargetAprv(PfTargetAprvVO vo) throws Exception {
		pfTargetAprvMapper.modifyPfTargetAprv(vo);
	}

	/**
	 * 영업목표 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfTargetAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfTargetAprv(PfTargetAprvVO vo) throws Exception {
		pfTargetAprvMapper.removePfTargetAprv(vo);
	}

	/**
	 * 영업목표 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfTargetAprvVO
	 * @return 조회한 영업목표 결재
	 * @exception Exception
	 */
	@Override
	public PfTargetAprvVO retrievePfTargetAprv(PfTargetAprvVO vo) throws Exception {
		PfTargetAprvVO resultVO = pfTargetAprvMapper.retrievePfTargetAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 영업목표 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfTargetAprvList(CmmDefaultVO searchVO) throws Exception {
		return pfTargetAprvMapper.retrievePfTargetAprvList(searchVO);
	}

	/**
	 * 영업목표 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfTargetAprvListCnt(CmmDefaultVO searchVO) {
		return pfTargetAprvMapper.retrievePfTargetAprvListCnt(searchVO);
	}

}
