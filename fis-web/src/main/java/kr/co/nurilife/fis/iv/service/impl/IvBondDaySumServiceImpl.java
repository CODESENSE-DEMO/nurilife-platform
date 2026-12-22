package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvBondDaySumService;
import kr.co.nurilife.fis.iv.service.IvBondDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : IvBondDaySumServiceImpl.java
 * @Description : 채권투자 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     장혜린         최초생성
 * @ 2015.04.07     황보람         CSR-2015-0622 컬럼 추가에 따른 수정
 * @ 2021.03.12     이정민         CSR-2021-0360 화면 항목 변경
 * @ 2022.07.11     한승우         CSR-2022-0513 권한 체크 추가
 * @ 2024.06.10     윤태식         CSR-2024-0454 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivBondDaySumService")
public class IvBondDaySumServiceImpl extends EgovAbstractServiceImpl implements IvBondDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvBondDaySumServiceImpl.class);

	/** IvBondDaySumDAO */
	@Resource(name = "ivBondDaySumDAO")
	private IvBondDaySumDAO ivBondDaySumDAO;

	/**
	 * 채권투자 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvBondDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvBondDaySum(IvBondDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ivBondDaySumDAO.insertIvBondDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 채권투자 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvBondDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvBondDaySum(IvBondDaySumVO vo) throws Exception {
		ivBondDaySumDAO.updateIvBondDaySum(vo);
	}

	/**
	 * 채권투자 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvBondDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvBondDaySum(IvBondDaySumVO vo) throws Exception {
		ivBondDaySumDAO.deleteIvBondDaySum(vo);
	}

	/**
	 * 채권투자 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondDaySumVO
	 * @return 조회한 채권투자 일집계
	 * @exception Exception
	 */
	@Override
	public IvBondDaySumVO selectIvBondDaySum(IvBondDaySumVO vo) throws Exception {
		IvBondDaySumVO resultVO = ivBondDaySumDAO.selectIvBondDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 채권투자 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvBondDaySumList(CmmDefaultVO searchVO) throws Exception {
		return ivBondDaySumDAO.selectIvBondDaySumList(searchVO);
	}

	/**
	 * 채권투자 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvBondDaySumListTotCnt(CmmDefaultVO searchVO) {
		return ivBondDaySumDAO.selectIvBondDaySumListTotCnt(searchVO);
	}

}
