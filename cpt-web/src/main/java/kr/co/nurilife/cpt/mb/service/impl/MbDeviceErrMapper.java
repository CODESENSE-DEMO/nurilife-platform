package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbDeviceErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbDeviceErrMapper.java
 * @Description : 등록기기 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     최동욱         최초생성
 * @ 2024.06.22     조은비         CSR-2024-0773 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbDeviceErrMapper")
public interface MbDeviceErrMapper {

	/** 등록기기 오류 등록 */
	void registMbDeviceErr(MbDeviceErrVO vo) throws Exception;

	/** 등록기기 오류 수정 */
	void modifyMbDeviceErr(MbDeviceErrVO vo) throws Exception;

	/** 등록기기 오류 삭제 */
	void removeMbDeviceErr(MbDeviceErrVO vo) throws Exception;

	/** 등록기기 오류 상세조회 */
	MbDeviceErrVO retrieveMbDeviceErr(MbDeviceErrVO vo) throws Exception;

	/** 등록기기 오류 목록조회 */
	List<?> retrieveMbDeviceErrList(CmmDefaultVO searchVO) throws Exception;

	/** 등록기기 오류 목록 건수 */
	int retrieveMbDeviceErrListCnt(CmmDefaultVO searchVO);

}
