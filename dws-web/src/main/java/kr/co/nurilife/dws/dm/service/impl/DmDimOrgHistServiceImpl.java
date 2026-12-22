package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimOrgHistService;
import kr.co.nurilife.dws.dm.service.DmDimOrgHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DmDimOrgHistServiceImpl.java
 * @Description : 조직차원 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     서준호         최초생성
 * @ 2022.07.05     최동욱         CSR-2022-0626 정렬순서 변경
 * @ 2022.12.08     황보람         CSR-2022-0314 페이징 오류 수정
 * @ 2024.05.03     서준호         CSR-2024-0867 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimOrgHistService")
public class DmDimOrgHistServiceImpl extends EgovAbstractServiceImpl implements DmDimOrgHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimOrgHistServiceImpl.class);

	/** DmDimOrgHistMapper */
	@Resource(name = "dmDimOrgHistMapper")
	private DmDimOrgHistMapper dmDimOrgHistMapper;

	/**
	 * 조직차원 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimOrgHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDmDimOrgHist(DmDimOrgHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dmDimOrgHistMapper.registDmDimOrgHist(vo);
		return vo.getOrgKey();
	}

	/**
	 * 조직차원 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimOrgHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDmDimOrgHist(DmDimOrgHistVO vo) throws Exception {
		dmDimOrgHistMapper.modifyDmDimOrgHist(vo);
	}

	/**
	 * 조직차원 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimOrgHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDmDimOrgHist(DmDimOrgHistVO vo) throws Exception {
		dmDimOrgHistMapper.removeDmDimOrgHist(vo);
	}

	/**
	 * 조직차원 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimOrgHistVO
	 * @return 조회한 조직차원 변경이력
	 * @exception Exception
	 */
	@Override
	public DmDimOrgHistVO retrieveDmDimOrgHist(DmDimOrgHistVO vo) throws Exception {
		DmDimOrgHistVO resultVO = dmDimOrgHistMapper.retrieveDmDimOrgHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 조직차원 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDmDimOrgHistList(CmmDefaultVO searchVO) throws Exception {
		return dmDimOrgHistMapper.retrieveDmDimOrgHistList(searchVO);
	}

	/**
	 * 조직차원 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDmDimOrgHistListCnt(CmmDefaultVO searchVO) {
		return dmDimOrgHistMapper.retrieveDmDimOrgHistListCnt(searchVO);
	}

}
