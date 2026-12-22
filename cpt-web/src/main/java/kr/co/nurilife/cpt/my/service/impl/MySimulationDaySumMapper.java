package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MySimulationDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MySimulationDaySumMapper.java
 * @Description : 해약환급금조회 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.17     한승우         최초생성
 * @ 2019.03.08     윤태식         CSR-2019-0288 금감원 지적사항 반영
 * @ 2020.09.26     박지영         CSR-2020-0683 신규 상품 대응
 * @ 2023.02.17     황보람         CSR-2023-0894 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mySimulationDaySumMapper")
public interface MySimulationDaySumMapper {

	/** 해약환급금조회 일집계 등록 */
	void registMySimulationDaySum(MySimulationDaySumVO vo) throws Exception;

	/** 해약환급금조회 일집계 수정 */
	void modifyMySimulationDaySum(MySimulationDaySumVO vo) throws Exception;

	/** 해약환급금조회 일집계 삭제 */
	void removeMySimulationDaySum(MySimulationDaySumVO vo) throws Exception;

	/** 해약환급금조회 일집계 상세조회 */
	MySimulationDaySumVO retrieveMySimulationDaySum(MySimulationDaySumVO vo) throws Exception;

	/** 해약환급금조회 일집계 목록조회 */
	List<?> retrieveMySimulationDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 해약환급금조회 일집계 목록 건수 */
	int retrieveMySimulationDaySumListCnt(CmmDefaultVO searchVO);

}
