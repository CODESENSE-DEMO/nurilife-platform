package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbDeviceVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbDeviceMapper.java
 * @Description : 등록기기 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     조은비         최초생성
 * @ 2019.07.24     강민호         CSR-2019-0160 개인정보 마스킹 적용
 * @ 2019.09.15     정수진         CSR-2019-0740 성능 개선(인덱스 힌트 추가)
 * @ 2022.08.04     장혜린         CSR-2022-0162 운영 오류 수정
 * @ 2024.06.09     황보람         CSR-2024-0057 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbDeviceMapper")
public interface MbDeviceMapper {

	/** 등록기기 등록 */
	void registMbDevice(MbDeviceVO vo) throws Exception;

	/** 등록기기 수정 */
	void modifyMbDevice(MbDeviceVO vo) throws Exception;

	/** 등록기기 삭제 */
	void removeMbDevice(MbDeviceVO vo) throws Exception;

	/** 등록기기 상세조회 */
	MbDeviceVO retrieveMbDevice(MbDeviceVO vo) throws Exception;

	/** 등록기기 목록조회 */
	List<?> retrieveMbDeviceList(CmmDefaultVO searchVO) throws Exception;

	/** 등록기기 목록 건수 */
	int retrieveMbDeviceListCnt(CmmDefaultVO searchVO);

}
