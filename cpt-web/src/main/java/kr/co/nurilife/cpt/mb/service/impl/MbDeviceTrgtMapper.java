package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbDeviceTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbDeviceTrgtMapper.java
 * @Description : 등록기기 처리대상 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     조은비         최초생성
 * @ 2022.07.01     황보람         CSR-2022-0161 신규 상품 대응
 * @ 2023.07.10     서준호         CSR-2023-0144 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbDeviceTrgtMapper")
public interface MbDeviceTrgtMapper {

	/** 등록기기 처리대상 등록 */
	void registMbDeviceTrgt(MbDeviceTrgtVO vo) throws Exception;

	/** 등록기기 처리대상 수정 */
	void modifyMbDeviceTrgt(MbDeviceTrgtVO vo) throws Exception;

	/** 등록기기 처리대상 삭제 */
	void removeMbDeviceTrgt(MbDeviceTrgtVO vo) throws Exception;

	/** 등록기기 처리대상 상세조회 */
	MbDeviceTrgtVO retrieveMbDeviceTrgt(MbDeviceTrgtVO vo) throws Exception;

	/** 등록기기 처리대상 목록조회 */
	List<?> retrieveMbDeviceTrgtList(CmmDefaultVO searchVO) throws Exception;

	/** 등록기기 처리대상 목록 건수 */
	int retrieveMbDeviceTrgtListCnt(CmmDefaultVO searchVO);

}
