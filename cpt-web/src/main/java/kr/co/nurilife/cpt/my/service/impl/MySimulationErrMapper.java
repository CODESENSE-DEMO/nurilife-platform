package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MySimulationErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MySimulationErrMapper.java
 * @Description : 해약환급금조회 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     김성훈         최초생성
 * @ 2019.08.17     김성훈         CSR-2019-0260 권한 체크 추가
 * @ 2022.10.01     황보람         CSR-2022-0185 불필요 로그 정리
 * @ 2023.12.19     정수진         CSR-2023-0053 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mySimulationErrMapper")
public interface MySimulationErrMapper {

	/** 해약환급금조회 오류 등록 */
	void registMySimulationErr(MySimulationErrVO vo) throws Exception;

	/** 해약환급금조회 오류 수정 */
	void modifyMySimulationErr(MySimulationErrVO vo) throws Exception;

	/** 해약환급금조회 오류 삭제 */
	void removeMySimulationErr(MySimulationErrVO vo) throws Exception;

	/** 해약환급금조회 오류 상세조회 */
	MySimulationErrVO retrieveMySimulationErr(MySimulationErrVO vo) throws Exception;

	/** 해약환급금조회 오류 목록조회 */
	List<?> retrieveMySimulationErrList(CmmDefaultVO searchVO) throws Exception;

	/** 해약환급금조회 오류 목록 건수 */
	int retrieveMySimulationErrListCnt(CmmDefaultVO searchVO);

}
