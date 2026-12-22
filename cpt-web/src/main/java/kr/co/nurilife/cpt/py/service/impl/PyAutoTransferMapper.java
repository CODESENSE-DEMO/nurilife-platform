package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyAutoTransferVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyAutoTransferMapper.java
 * @Description : 자동이체신청 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     윤태식         최초생성
 * @ 2020.06.01     강민호         CSR-2020-0823 화면 항목 변경
 * @ 2020.11.22     김성훈         CSR-2020-0433 정렬순서 변경
 * @ 2024.03.26     임재현         CSR-2024-0720 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyAutoTransferMapper")
public interface PyAutoTransferMapper {

	/** 자동이체신청 등록 */
	void registPyAutoTransfer(PyAutoTransferVO vo) throws Exception;

	/** 자동이체신청 수정 */
	void modifyPyAutoTransfer(PyAutoTransferVO vo) throws Exception;

	/** 자동이체신청 삭제 */
	void removePyAutoTransfer(PyAutoTransferVO vo) throws Exception;

	/** 자동이체신청 상세조회 */
	PyAutoTransferVO retrievePyAutoTransfer(PyAutoTransferVO vo) throws Exception;

	/** 자동이체신청 목록조회 */
	List<?> retrievePyAutoTransferList(CmmDefaultVO searchVO) throws Exception;

	/** 자동이체신청 목록 건수 */
	int retrievePyAutoTransferListCnt(CmmDefaultVO searchVO);

}
