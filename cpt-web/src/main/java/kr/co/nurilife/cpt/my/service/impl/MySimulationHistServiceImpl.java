package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MySimulationHistService;
import kr.co.nurilife.cpt.my.service.MySimulationHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MySimulationHistServiceImpl.java
 * @Description : 해약환급금조회 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     김성훈         최초생성
 * @ 2019.09.09     조은비         CSR-2019-0077 금감원 지적사항 반영
 * @ 2020.07.15     신미경         CSR-2020-0641 개인정보 마스킹 적용
 * @ 2021.06.10     정수진         CSR-2021-0107 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mySimulationHistService")
public class MySimulationHistServiceImpl extends EgovAbstractServiceImpl implements MySimulationHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MySimulationHistServiceImpl.class);

	/** MySimulationHistMapper */
	@Resource(name = "mySimulationHistMapper")
	private MySimulationHistMapper mySimulationHistMapper;

	/**
	 * 해약환급금조회 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MySimulationHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMySimulationHist(MySimulationHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mySimulationHistMapper.registMySimulationHist(vo);
		return vo.getSimulNo();
	}

	/**
	 * 해약환급금조회 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MySimulationHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMySimulationHist(MySimulationHistVO vo) throws Exception {
		mySimulationHistMapper.modifyMySimulationHist(vo);
	}

	/**
	 * 해약환급금조회 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MySimulationHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMySimulationHist(MySimulationHistVO vo) throws Exception {
		mySimulationHistMapper.removeMySimulationHist(vo);
	}

	/**
	 * 해약환급금조회 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationHistVO
	 * @return 조회한 해약환급금조회 변경이력
	 * @exception Exception
	 */
	@Override
	public MySimulationHistVO retrieveMySimulationHist(MySimulationHistVO vo) throws Exception {
		MySimulationHistVO resultVO = mySimulationHistMapper.retrieveMySimulationHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해약환급금조회 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMySimulationHistList(CmmDefaultVO searchVO) throws Exception {
		return mySimulationHistMapper.retrieveMySimulationHistList(searchVO);
	}

	/**
	 * 해약환급금조회 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMySimulationHistListCnt(CmmDefaultVO searchVO) {
		return mySimulationHistMapper.retrieveMySimulationHistListCnt(searchVO);
	}

}
