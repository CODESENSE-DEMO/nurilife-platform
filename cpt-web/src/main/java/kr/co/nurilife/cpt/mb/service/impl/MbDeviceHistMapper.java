package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbDeviceHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbDeviceHistMapper.java
 * @Description : 등록기기 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     윤태식         최초생성
 * @ 2019.02.08     신미경         CSR-2019-0571 운영 오류 수정
 * @ 2020.02.02     윤태식         CSR-2020-0457 개인정보 마스킹 적용
 * @ 2023.09.08     한승우         CSR-2023-0726 금감원 지적사항 반영
 * @ 2024.09.19     한승우         CSR-2024-0286 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbDeviceHistMapper")
public interface MbDeviceHistMapper {

	/** 등록기기 변경이력 등록 */
	void registMbDeviceHist(MbDeviceHistVO vo) throws Exception;

	/** 등록기기 변경이력 수정 */
	void modifyMbDeviceHist(MbDeviceHistVO vo) throws Exception;

	/** 등록기기 변경이력 삭제 */
	void removeMbDeviceHist(MbDeviceHistVO vo) throws Exception;

	/** 등록기기 변경이력 상세조회 */
	MbDeviceHistVO retrieveMbDeviceHist(MbDeviceHistVO vo) throws Exception;

	/** 등록기기 변경이력 목록조회 */
	List<?> retrieveMbDeviceHistList(CmmDefaultVO searchVO) throws Exception;

	/** 등록기기 변경이력 목록 건수 */
	int retrieveMbDeviceHistListCnt(CmmDefaultVO searchVO);

}
