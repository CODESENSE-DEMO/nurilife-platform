package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpKpiCrctService;
import kr.co.nurilife.dws.kp.service.KpKpiCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : KpKpiCrctServiceImpl.java
 * @Description : 핵심지표 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     윤태식         최초생성
 * @ 2018.06.14     장혜린         CSR-2018-0308 금감원 지적사항 반영
 * @ 2021.04.07     정수진         CSR-2021-0472 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpKpiCrctService")
public class KpKpiCrctServiceImpl extends EgovAbstractServiceImpl implements KpKpiCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpKpiCrctServiceImpl.class);

	/** KpKpiCrctMapper */
	@Resource(name = "kpKpiCrctMapper")
	private KpKpiCrctMapper kpKpiCrctMapper;

	/**
	 * 핵심지표 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpKpiCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpKpiCrct(KpKpiCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		kpKpiCrctMapper.registKpKpiCrct(vo);
		return vo.getKpiNo();
	}

	/**
	 * 핵심지표 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpKpiCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpKpiCrct(KpKpiCrctVO vo) throws Exception {
		kpKpiCrctMapper.modifyKpKpiCrct(vo);
	}

	/**
	 * 핵심지표 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpKpiCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpKpiCrct(KpKpiCrctVO vo) throws Exception {
		kpKpiCrctMapper.removeKpKpiCrct(vo);
	}

	/**
	 * 핵심지표 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpKpiCrctVO
	 * @return 조회한 핵심지표 정정
	 * @exception Exception
	 */
	@Override
	public KpKpiCrctVO retrieveKpKpiCrct(KpKpiCrctVO vo) throws Exception {
		KpKpiCrctVO resultVO = kpKpiCrctMapper.retrieveKpKpiCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 핵심지표 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpKpiCrctList(CmmDefaultVO searchVO) throws Exception {
		return kpKpiCrctMapper.retrieveKpKpiCrctList(searchVO);
	}

	/**
	 * 핵심지표 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpKpiCrctListCnt(CmmDefaultVO searchVO) {
		return kpKpiCrctMapper.retrieveKpKpiCrctListCnt(searchVO);
	}

}
