package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MySimulationDtlService;
import kr.co.nurilife.cpt.my.service.MySimulationDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MySimulationDtlServiceImpl.java
 * @Description : 해약환급금조회 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     강민호         최초생성
 * @ 2019.06.18     오지은         CSR-2019-0695 불필요 로그 정리
 * @ 2024.04.03     정수진         CSR-2024-0824 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mySimulationDtlService")
public class MySimulationDtlServiceImpl extends EgovAbstractServiceImpl implements MySimulationDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MySimulationDtlServiceImpl.class);

	/** MySimulationDtlMapper */
	@Resource(name = "mySimulationDtlMapper")
	private MySimulationDtlMapper mySimulationDtlMapper;

	/**
	 * 해약환급금조회 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MySimulationDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMySimulationDtl(MySimulationDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mySimulationDtlMapper.registMySimulationDtl(vo);
		return vo.getSimulNo();
	}

	/**
	 * 해약환급금조회 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MySimulationDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMySimulationDtl(MySimulationDtlVO vo) throws Exception {
		mySimulationDtlMapper.modifyMySimulationDtl(vo);
	}

	/**
	 * 해약환급금조회 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MySimulationDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMySimulationDtl(MySimulationDtlVO vo) throws Exception {
		mySimulationDtlMapper.removeMySimulationDtl(vo);
	}

	/**
	 * 해약환급금조회 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationDtlVO
	 * @return 조회한 해약환급금조회 상세
	 * @exception Exception
	 */
	@Override
	public MySimulationDtlVO retrieveMySimulationDtl(MySimulationDtlVO vo) throws Exception {
		MySimulationDtlVO resultVO = mySimulationDtlMapper.retrieveMySimulationDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해약환급금조회 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMySimulationDtlList(CmmDefaultVO searchVO) throws Exception {
		return mySimulationDtlMapper.retrieveMySimulationDtlList(searchVO);
	}

	/**
	 * 해약환급금조회 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 상세 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMySimulationDtlListCnt(CmmDefaultVO searchVO) {
		return mySimulationDtlMapper.retrieveMySimulationDtlListCnt(searchVO);
	}

}
