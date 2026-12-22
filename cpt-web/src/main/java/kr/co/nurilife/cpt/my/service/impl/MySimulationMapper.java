package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MySimulationVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MySimulationMapper.java
 * @Description : 해약환급금조회 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     권혁진         최초생성
 * @ 2019.01.11     강민호         CSR-2019-0868 컬럼 추가에 따른 수정
 * @ 2019.01.19     정수진         CSR-2019-0020 화면 항목 변경
 * @ 2020.07.11     신미경         CSR-2020-0195 금감원 지적사항 반영
 * @ 2024.04.01     정수진         CSR-2024-0268 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mySimulationMapper")
public interface MySimulationMapper {

	/** 해약환급금조회 등록 */
	void registMySimulation(MySimulationVO vo) throws Exception;

	/** 해약환급금조회 수정 */
	void modifyMySimulation(MySimulationVO vo) throws Exception;

	/** 해약환급금조회 삭제 */
	void removeMySimulation(MySimulationVO vo) throws Exception;

	/** 해약환급금조회 상세조회 */
	MySimulationVO retrieveMySimulation(MySimulationVO vo) throws Exception;

	/** 해약환급금조회 목록조회 */
	List<?> retrieveMySimulationList(CmmDefaultVO searchVO) throws Exception;

	/** 해약환급금조회 목록 건수 */
	int retrieveMySimulationListCnt(CmmDefaultVO searchVO);

}
