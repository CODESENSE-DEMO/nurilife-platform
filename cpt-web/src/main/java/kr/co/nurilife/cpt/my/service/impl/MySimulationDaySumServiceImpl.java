package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MySimulationDaySumService;
import kr.co.nurilife.cpt.my.service.MySimulationDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MySimulationDaySumServiceImpl.java
 * @Description : 해약환급금조회 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     조은비         최초생성
 * @ 2021.04.13     권혁진         CSR-2021-0296 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mySimulationDaySumService")
public class MySimulationDaySumServiceImpl extends EgovAbstractServiceImpl implements MySimulationDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MySimulationDaySumServiceImpl.class);

	/** MySimulationDaySumMapper */
	@Resource(name = "mySimulationDaySumMapper")
	private MySimulationDaySumMapper mySimulationDaySumMapper;

	/**
	 * 해약환급금조회 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MySimulationDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMySimulationDaySum(MySimulationDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mySimulationDaySumMapper.registMySimulationDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 해약환급금조회 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MySimulationDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMySimulationDaySum(MySimulationDaySumVO vo) throws Exception {
		mySimulationDaySumMapper.modifyMySimulationDaySum(vo);
	}

	/**
	 * 해약환급금조회 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MySimulationDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMySimulationDaySum(MySimulationDaySumVO vo) throws Exception {
		mySimulationDaySumMapper.removeMySimulationDaySum(vo);
	}

	/**
	 * 해약환급금조회 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationDaySumVO
	 * @return 조회한 해약환급금조회 일집계
	 * @exception Exception
	 */
	@Override
	public MySimulationDaySumVO retrieveMySimulationDaySum(MySimulationDaySumVO vo) throws Exception {
		MySimulationDaySumVO resultVO = mySimulationDaySumMapper.retrieveMySimulationDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해약환급금조회 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMySimulationDaySumList(CmmDefaultVO searchVO) throws Exception {
		return mySimulationDaySumMapper.retrieveMySimulationDaySumList(searchVO);
	}

	/**
	 * 해약환급금조회 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMySimulationDaySumListCnt(CmmDefaultVO searchVO) {
		return mySimulationDaySumMapper.retrieveMySimulationDaySumListCnt(searchVO);
	}

}
