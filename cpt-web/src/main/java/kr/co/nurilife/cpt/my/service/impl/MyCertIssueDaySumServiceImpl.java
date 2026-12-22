package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MyCertIssueDaySumService;
import kr.co.nurilife.cpt.my.service.MyCertIssueDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MyCertIssueDaySumServiceImpl.java
 * @Description : 증명서발급 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     신미경         최초생성
 * @ 2022.07.26     한승우         CSR-2022-0679 개인정보 마스킹 적용
 * @ 2023.02.25     이정민         CSR-2023-0720 조회조건 추가
 * @ 2024.06.11     조은비         CSR-2024-0569 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("myCertIssueDaySumService")
public class MyCertIssueDaySumServiceImpl extends EgovAbstractServiceImpl implements MyCertIssueDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyCertIssueDaySumServiceImpl.class);

	/** MyCertIssueDaySumMapper */
	@Resource(name = "myCertIssueDaySumMapper")
	private MyCertIssueDaySumMapper myCertIssueDaySumMapper;

	/**
	 * 증명서발급 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyCertIssueDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMyCertIssueDaySum(MyCertIssueDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		myCertIssueDaySumMapper.registMyCertIssueDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 증명서발급 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyCertIssueDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMyCertIssueDaySum(MyCertIssueDaySumVO vo) throws Exception {
		myCertIssueDaySumMapper.modifyMyCertIssueDaySum(vo);
	}

	/**
	 * 증명서발급 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyCertIssueDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMyCertIssueDaySum(MyCertIssueDaySumVO vo) throws Exception {
		myCertIssueDaySumMapper.removeMyCertIssueDaySum(vo);
	}

	/**
	 * 증명서발급 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyCertIssueDaySumVO
	 * @return 조회한 증명서발급 일집계
	 * @exception Exception
	 */
	@Override
	public MyCertIssueDaySumVO retrieveMyCertIssueDaySum(MyCertIssueDaySumVO vo) throws Exception {
		MyCertIssueDaySumVO resultVO = myCertIssueDaySumMapper.retrieveMyCertIssueDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 증명서발급 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMyCertIssueDaySumList(CmmDefaultVO searchVO) throws Exception {
		return myCertIssueDaySumMapper.retrieveMyCertIssueDaySumList(searchVO);
	}

	/**
	 * 증명서발급 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMyCertIssueDaySumListCnt(CmmDefaultVO searchVO) {
		return myCertIssueDaySumMapper.retrieveMyCertIssueDaySumListCnt(searchVO);
	}

}
