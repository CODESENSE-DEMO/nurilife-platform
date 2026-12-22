package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyAutoTransferErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyAutoTransferErrMapper.java
 * @Description : 자동이체신청 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     권혁진         최초생성
 * @ 2019.07.18     황보람         CSR-2019-0515 조회조건 추가
 * @ 2020.08.08     조은비         CSR-2020-0421 불필요 로그 정리
 * @ 2021.08.08     최동욱         CSR-2021-0758 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyAutoTransferErrMapper")
public interface PyAutoTransferErrMapper {

	/** 자동이체신청 오류 등록 */
	void registPyAutoTransferErr(PyAutoTransferErrVO vo) throws Exception;

	/** 자동이체신청 오류 수정 */
	void modifyPyAutoTransferErr(PyAutoTransferErrVO vo) throws Exception;

	/** 자동이체신청 오류 삭제 */
	void removePyAutoTransferErr(PyAutoTransferErrVO vo) throws Exception;

	/** 자동이체신청 오류 상세조회 */
	PyAutoTransferErrVO retrievePyAutoTransferErr(PyAutoTransferErrVO vo) throws Exception;

	/** 자동이체신청 오류 목록조회 */
	List<?> retrievePyAutoTransferErrList(CmmDefaultVO searchVO) throws Exception;

	/** 자동이체신청 오류 목록 건수 */
	int retrievePyAutoTransferErrListCnt(CmmDefaultVO searchVO);

}
