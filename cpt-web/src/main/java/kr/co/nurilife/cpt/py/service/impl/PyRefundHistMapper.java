package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyRefundHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyRefundHistMapper.java
 * @Description : 환급금지급 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     이정민         최초생성
 * @ 2021.12.05     강민호         CSR-2021-0383 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyRefundHistMapper")
public interface PyRefundHistMapper {

	/** 환급금지급 변경이력 등록 */
	void registPyRefundHist(PyRefundHistVO vo) throws Exception;

	/** 환급금지급 변경이력 수정 */
	void modifyPyRefundHist(PyRefundHistVO vo) throws Exception;

	/** 환급금지급 변경이력 삭제 */
	void removePyRefundHist(PyRefundHistVO vo) throws Exception;

	/** 환급금지급 변경이력 상세조회 */
	PyRefundHistVO retrievePyRefundHist(PyRefundHistVO vo) throws Exception;

	/** 환급금지급 변경이력 목록조회 */
	List<?> retrievePyRefundHistList(CmmDefaultVO searchVO) throws Exception;

	/** 환급금지급 변경이력 목록 건수 */
	int retrievePyRefundHistListCnt(CmmDefaultVO searchVO);

}
