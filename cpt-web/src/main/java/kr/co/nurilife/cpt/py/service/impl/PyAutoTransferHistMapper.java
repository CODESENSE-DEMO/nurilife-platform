package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyAutoTransferHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyAutoTransferHistMapper.java
 * @Description : 자동이체신청 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     정수진         최초생성
 * @ 2019.08.27     정수진         CSR-2019-0534 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyAutoTransferHistMapper")
public interface PyAutoTransferHistMapper {

	/** 자동이체신청 변경이력 등록 */
	void registPyAutoTransferHist(PyAutoTransferHistVO vo) throws Exception;

	/** 자동이체신청 변경이력 수정 */
	void modifyPyAutoTransferHist(PyAutoTransferHistVO vo) throws Exception;

	/** 자동이체신청 변경이력 삭제 */
	void removePyAutoTransferHist(PyAutoTransferHistVO vo) throws Exception;

	/** 자동이체신청 변경이력 상세조회 */
	PyAutoTransferHistVO retrievePyAutoTransferHist(PyAutoTransferHistVO vo) throws Exception;

	/** 자동이체신청 변경이력 목록조회 */
	List<?> retrievePyAutoTransferHistList(CmmDefaultVO searchVO) throws Exception;

	/** 자동이체신청 변경이력 목록 건수 */
	int retrievePyAutoTransferHistListCnt(CmmDefaultVO searchVO);

}
