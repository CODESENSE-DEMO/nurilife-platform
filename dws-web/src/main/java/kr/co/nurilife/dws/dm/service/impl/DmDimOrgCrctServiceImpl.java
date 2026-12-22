package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimOrgCrctService;
import kr.co.nurilife.dws.dm.service.DmDimOrgCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DmDimOrgCrctServiceImpl.java
 * @Description : 조직차원 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     최동욱         최초생성
 * @ 2019.05.12     강민호         CSR-2019-0311 차세대 전환 대응
 * @ 2019.09.17     정수진         CSR-2019-0104 페이징 오류 수정
 * @ 2022.11.14     권혁진         CSR-2022-0102 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimOrgCrctService")
public class DmDimOrgCrctServiceImpl extends EgovAbstractServiceImpl implements DmDimOrgCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimOrgCrctServiceImpl.class);

	/** DmDimOrgCrctMapper */
	@Resource(name = "dmDimOrgCrctMapper")
	private DmDimOrgCrctMapper dmDimOrgCrctMapper;

	/**
	 * 조직차원 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimOrgCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDmDimOrgCrct(DmDimOrgCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dmDimOrgCrctMapper.registDmDimOrgCrct(vo);
		return vo.getOrgKey();
	}

	/**
	 * 조직차원 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimOrgCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDmDimOrgCrct(DmDimOrgCrctVO vo) throws Exception {
		dmDimOrgCrctMapper.modifyDmDimOrgCrct(vo);
	}

	/**
	 * 조직차원 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimOrgCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDmDimOrgCrct(DmDimOrgCrctVO vo) throws Exception {
		dmDimOrgCrctMapper.removeDmDimOrgCrct(vo);
	}

	/**
	 * 조직차원 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimOrgCrctVO
	 * @return 조회한 조직차원 정정
	 * @exception Exception
	 */
	@Override
	public DmDimOrgCrctVO retrieveDmDimOrgCrct(DmDimOrgCrctVO vo) throws Exception {
		DmDimOrgCrctVO resultVO = dmDimOrgCrctMapper.retrieveDmDimOrgCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 조직차원 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDmDimOrgCrctList(CmmDefaultVO searchVO) throws Exception {
		return dmDimOrgCrctMapper.retrieveDmDimOrgCrctList(searchVO);
	}

	/**
	 * 조직차원 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDmDimOrgCrctListCnt(CmmDefaultVO searchVO) {
		return dmDimOrgCrctMapper.retrieveDmDimOrgCrctListCnt(searchVO);
	}

}
