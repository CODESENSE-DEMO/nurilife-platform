package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MySimulationErrService;
import kr.co.nurilife.cpt.my.service.MySimulationErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MySimulationErrServiceImpl.java
 * @Description : 해약환급금조회 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     오지은         최초생성
 * @ 2020.02.28     윤태식         CSR-2020-0199 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mySimulationErrService")
public class MySimulationErrServiceImpl extends EgovAbstractServiceImpl implements MySimulationErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MySimulationErrServiceImpl.class);

	/** MySimulationErrMapper */
	@Resource(name = "mySimulationErrMapper")
	private MySimulationErrMapper mySimulationErrMapper;

	/**
	 * 해약환급금조회 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MySimulationErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMySimulationErr(MySimulationErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mySimulationErrMapper.registMySimulationErr(vo);
		return vo.getSimulNo();
	}

	/**
	 * 해약환급금조회 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MySimulationErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMySimulationErr(MySimulationErrVO vo) throws Exception {
		mySimulationErrMapper.modifyMySimulationErr(vo);
	}

	/**
	 * 해약환급금조회 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MySimulationErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMySimulationErr(MySimulationErrVO vo) throws Exception {
		mySimulationErrMapper.removeMySimulationErr(vo);
	}

	/**
	 * 해약환급금조회 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationErrVO
	 * @return 조회한 해약환급금조회 오류
	 * @exception Exception
	 */
	@Override
	public MySimulationErrVO retrieveMySimulationErr(MySimulationErrVO vo) throws Exception {
		MySimulationErrVO resultVO = mySimulationErrMapper.retrieveMySimulationErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해약환급금조회 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMySimulationErrList(CmmDefaultVO searchVO) throws Exception {
		return mySimulationErrMapper.retrieveMySimulationErrList(searchVO);
	}

	/**
	 * 해약환급금조회 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMySimulationErrListCnt(CmmDefaultVO searchVO) {
		return mySimulationErrMapper.retrieveMySimulationErrListCnt(searchVO);
	}

}
