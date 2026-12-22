package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyOnlinePayDaySumService;
import kr.co.nurilife.cpt.py.service.PyOnlinePayDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PyOnlinePayDaySumServiceImpl.java
 * @Description : 온라인납입 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     황보람         최초생성
 * @ 2021.12.15     권혁진         CSR-2021-0801 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyOnlinePayDaySumService")
public class PyOnlinePayDaySumServiceImpl extends EgovAbstractServiceImpl implements PyOnlinePayDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyOnlinePayDaySumServiceImpl.class);

	/** PyOnlinePayDaySumMapper */
	@Resource(name = "pyOnlinePayDaySumMapper")
	private PyOnlinePayDaySumMapper pyOnlinePayDaySumMapper;

	/**
	 * 온라인납입 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyOnlinePayDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPyOnlinePayDaySum(PyOnlinePayDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pyOnlinePayDaySumMapper.registPyOnlinePayDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 온라인납입 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyOnlinePayDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPyOnlinePayDaySum(PyOnlinePayDaySumVO vo) throws Exception {
		pyOnlinePayDaySumMapper.modifyPyOnlinePayDaySum(vo);
	}

	/**
	 * 온라인납입 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyOnlinePayDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePyOnlinePayDaySum(PyOnlinePayDaySumVO vo) throws Exception {
		pyOnlinePayDaySumMapper.removePyOnlinePayDaySum(vo);
	}

	/**
	 * 온라인납입 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyOnlinePayDaySumVO
	 * @return 조회한 온라인납입 일집계
	 * @exception Exception
	 */
	@Override
	public PyOnlinePayDaySumVO retrievePyOnlinePayDaySum(PyOnlinePayDaySumVO vo) throws Exception {
		PyOnlinePayDaySumVO resultVO = pyOnlinePayDaySumMapper.retrievePyOnlinePayDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 온라인납입 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePyOnlinePayDaySumList(CmmDefaultVO searchVO) throws Exception {
		return pyOnlinePayDaySumMapper.retrievePyOnlinePayDaySumList(searchVO);
	}

	/**
	 * 온라인납입 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePyOnlinePayDaySumListCnt(CmmDefaultVO searchVO) {
		return pyOnlinePayDaySumMapper.retrievePyOnlinePayDaySumListCnt(searchVO);
	}

}
