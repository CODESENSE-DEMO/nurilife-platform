package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaPayCycleChgVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaPayCycleChgMapper.java
 * @Description : 납입주기변경 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.20     최동욱         최초생성
 * @ 2021.04.03     조은비         CSR-2021-0548 운영 오류 수정
 * @ 2022.04.07     권혁진         CSR-2022-0193 성능 개선(인덱스 힌트 추가)
 * @ 2022.08.18     윤태식         CSR-2022-0529 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2016.05.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paPayCycleChgMapper")
public interface PaPayCycleChgMapper {

	/** 납입주기변경 등록 */
	void registPaPayCycleChg(PaPayCycleChgVO vo) throws Exception;

	/** 납입주기변경 수정 */
	void modifyPaPayCycleChg(PaPayCycleChgVO vo) throws Exception;

	/** 납입주기변경 삭제 */
	void removePaPayCycleChg(PaPayCycleChgVO vo) throws Exception;

	/** 납입주기변경 상세조회 */
	PaPayCycleChgVO retrievePaPayCycleChg(PaPayCycleChgVO vo) throws Exception;

	/** 납입주기변경 목록조회 */
	List<?> retrievePaPayCycleChgList(CmmDefaultVO searchVO) throws Exception;

	/** 납입주기변경 목록 건수 */
	int retrievePaPayCycleChgListCnt(CmmDefaultVO searchVO);

}
