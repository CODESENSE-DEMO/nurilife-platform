package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimProductHistService;
import kr.co.nurilife.dws.dm.service.DmDimProductHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DmDimProductHistServiceImpl.java
 * @Description : 상품차원 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     오지은         최초생성
 * @ 2018.09.01     김성훈         CSR-2018-0399 차세대 전환 대응
 * @ 2020.06.01     한승우         CSR-2020-0879 조회조건 추가
 * @ 2020.06.12     최동욱         CSR-2020-0886 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimProductHistService")
public class DmDimProductHistServiceImpl extends EgovAbstractServiceImpl implements DmDimProductHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimProductHistServiceImpl.class);

	/** DmDimProductHistMapper */
	@Resource(name = "dmDimProductHistMapper")
	private DmDimProductHistMapper dmDimProductHistMapper;

	/**
	 * 상품차원 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimProductHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDmDimProductHist(DmDimProductHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dmDimProductHistMapper.registDmDimProductHist(vo);
		return vo.getProdKey();
	}

	/**
	 * 상품차원 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimProductHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDmDimProductHist(DmDimProductHistVO vo) throws Exception {
		dmDimProductHistMapper.modifyDmDimProductHist(vo);
	}

	/**
	 * 상품차원 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimProductHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDmDimProductHist(DmDimProductHistVO vo) throws Exception {
		dmDimProductHistMapper.removeDmDimProductHist(vo);
	}

	/**
	 * 상품차원 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimProductHistVO
	 * @return 조회한 상품차원 변경이력
	 * @exception Exception
	 */
	@Override
	public DmDimProductHistVO retrieveDmDimProductHist(DmDimProductHistVO vo) throws Exception {
		DmDimProductHistVO resultVO = dmDimProductHistMapper.retrieveDmDimProductHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상품차원 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDmDimProductHistList(CmmDefaultVO searchVO) throws Exception {
		return dmDimProductHistMapper.retrieveDmDimProductHistList(searchVO);
	}

	/**
	 * 상품차원 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDmDimProductHistListCnt(CmmDefaultVO searchVO) {
		return dmDimProductHistMapper.retrieveDmDimProductHistListCnt(searchVO);
	}

}
