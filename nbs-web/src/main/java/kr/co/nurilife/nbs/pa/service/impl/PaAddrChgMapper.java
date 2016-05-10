package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaAddrChgVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaAddrChgMapper.java
 * @Description : 주소변경 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.04     임재현         최초생성
 * @ 2022.04.09     최동욱         CSR-2022-0686 금감원 지적사항 반영
 * @ 2022.08.21     윤태식         CSR-2022-0284 개인정보 마스킹 적용
 * @ 2023.03.26     신미경         CSR-2023-0277 불필요 로그 정리
 * @ 2024.05.14     황보람         CSR-2024-0035 컬럼 추가에 따른 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2016.05.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paAddrChgMapper")
public interface PaAddrChgMapper {

	/** 주소변경 등록 */
	void registPaAddrChg(PaAddrChgVO vo) throws Exception;

	/** 주소변경 수정 */
	void modifyPaAddrChg(PaAddrChgVO vo) throws Exception;

	/** 주소변경 삭제 */
	void removePaAddrChg(PaAddrChgVO vo) throws Exception;

	/** 주소변경 상세조회 */
	PaAddrChgVO retrievePaAddrChg(PaAddrChgVO vo) throws Exception;

	/** 주소변경 목록조회 */
	List<?> retrievePaAddrChgList(CmmDefaultVO searchVO) throws Exception;

	/** 주소변경 목록 건수 */
	int retrievePaAddrChgListCnt(CmmDefaultVO searchVO);

}
