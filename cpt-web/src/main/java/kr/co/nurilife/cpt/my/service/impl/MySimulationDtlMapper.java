package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MySimulationDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MySimulationDtlMapper.java
 * @Description : 해약환급금조회 상세 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     이정민         최초생성
 * @ 2020.02.14     권혁진         CSR-2020-0418 권한 체크 추가
 * @ 2020.07.02     권혁진         CSR-2020-0195 차세대 전환 대응
 * @ 2023.03.21     최동욱         CSR-2023-0031 금감원 지적사항 반영
 * @ 2024.12.22     정수진         CSR-2024-0804 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mySimulationDtlMapper")
public interface MySimulationDtlMapper {

	/** 해약환급금조회 상세 등록 */
	void registMySimulationDtl(MySimulationDtlVO vo) throws Exception;

	/** 해약환급금조회 상세 수정 */
	void modifyMySimulationDtl(MySimulationDtlVO vo) throws Exception;

	/** 해약환급금조회 상세 삭제 */
	void removeMySimulationDtl(MySimulationDtlVO vo) throws Exception;

	/** 해약환급금조회 상세 상세조회 */
	MySimulationDtlVO retrieveMySimulationDtl(MySimulationDtlVO vo) throws Exception;

	/** 해약환급금조회 상세 목록조회 */
	List<?> retrieveMySimulationDtlList(CmmDefaultVO searchVO) throws Exception;

	/** 해약환급금조회 상세 목록 건수 */
	int retrieveMySimulationDtlListCnt(CmmDefaultVO searchVO);

}
