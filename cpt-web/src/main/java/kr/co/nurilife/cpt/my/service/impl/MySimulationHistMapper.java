package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MySimulationHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MySimulationHistMapper.java
 * @Description : 해약환급금조회 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     장혜린         최초생성
 * @ 2019.04.15     윤태식         CSR-2019-0056 정렬순서 변경
 * @ 2020.02.26     장혜린         CSR-2020-0136 예외처리 보완
 * @ 2022.12.24     임재현         CSR-2022-0530 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mySimulationHistMapper")
public interface MySimulationHistMapper {

	/** 해약환급금조회 변경이력 등록 */
	void registMySimulationHist(MySimulationHistVO vo) throws Exception;

	/** 해약환급금조회 변경이력 수정 */
	void modifyMySimulationHist(MySimulationHistVO vo) throws Exception;

	/** 해약환급금조회 변경이력 삭제 */
	void removeMySimulationHist(MySimulationHistVO vo) throws Exception;

	/** 해약환급금조회 변경이력 상세조회 */
	MySimulationHistVO retrieveMySimulationHist(MySimulationHistVO vo) throws Exception;

	/** 해약환급금조회 변경이력 목록조회 */
	List<?> retrieveMySimulationHistList(CmmDefaultVO searchVO) throws Exception;

	/** 해약환급금조회 변경이력 목록 건수 */
	int retrieveMySimulationHistListCnt(CmmDefaultVO searchVO);

}
