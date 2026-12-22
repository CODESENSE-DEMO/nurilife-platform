package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MySimulationService;
import kr.co.nurilife.cpt.my.service.MySimulationVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.my.service.MySimulationFlow;
import kr.co.nurilife.cpt.my.service.MySimulationValidator;

/**
 * @Class Name : MySimulationServiceImpl.java
 * @Description : 해약환급금조회 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     윤태식         최초생성
 * @ 2019.07.23     권혁진         CSR-2019-0511 정렬순서 변경
 * @ 2021.04.13     서준호         CSR-2021-0028 상품 개정 반영
 * @ 2021.06.20     조은비         CSR-2021-0616 금감원 지적사항 반영
 * @ 2022.06.26     권혁진         CSR-2022-0487 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mySimulationService")
public class MySimulationServiceImpl extends EgovAbstractServiceImpl implements MySimulationService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MySimulationServiceImpl.class);

	/** MySimulationMapper */
	@Resource(name = "mySimulationMapper")
	private MySimulationMapper mySimulationMapper;

	@Resource(name = "mySimulationProcMapper")
	private MySimulationProcMapper mySimulationProcMapper;

	/**
	 * 해약환급금조회을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MySimulationVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMySimulation(MySimulationVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(MySimulationFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		MySimulationValidator.check(vo);
		mySimulationMapper.registMySimulation(vo);
		return vo.getSimulNo();
	}

	/**
	 * 해약환급금조회을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MySimulationVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMySimulation(MySimulationVO vo) throws Exception {
		MySimulationVO saved = lock(vo);
		if (!MySimulationFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(MySimulationFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		MySimulationValidator.check(vo);
		mySimulationMapper.modifyMySimulation(vo);
	}

	/**
	 * 해약환급금조회을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MySimulationVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMySimulation(MySimulationVO vo) throws Exception {
		MySimulationVO saved = lock(vo);
		if (!MySimulationFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + MySimulationFlow.RULE.stateName(saved.getStatCd()));
		}
		mySimulationMapper.removeMySimulation(vo);
	}

	/**
	 * 해약환급금조회을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationVO
	 * @return 조회한 해약환급금조회
	 * @exception Exception
	 */
	@Override
	public MySimulationVO retrieveMySimulation(MySimulationVO vo) throws Exception {
		MySimulationVO resultVO = mySimulationMapper.retrieveMySimulation(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해약환급금조회 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMySimulationList(CmmDefaultVO searchVO) throws Exception {
		return mySimulationMapper.retrieveMySimulationList(searchVO);
	}

	/**
	 * 해약환급금조회 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMySimulationListCnt(CmmDefaultVO searchVO) {
		return mySimulationMapper.retrieveMySimulationListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private MySimulationVO lock(MySimulationVO vo) throws Exception {
		MySimulationVO saved = mySimulationProcMapper.selectForUpdate(vo.getSimulNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
