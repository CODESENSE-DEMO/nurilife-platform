package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyRefundReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyRefundReconMapper.java
 * @Description : 환급금지급 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.16     한승우         최초생성
 * @ 2020.08.14     임재현         CSR-2020-0802 검색조건 기본값 변경
 * @ 2020.09.02     권혁진         CSR-2020-0853 조회조건 추가
 * @ 2024.10.11     박지영         CSR-2024-0541 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyRefundReconMapper")
public interface PyRefundReconMapper {

	/** 환급금지급 대사 등록 */
	void registPyRefundRecon(PyRefundReconVO vo) throws Exception;

	/** 환급금지급 대사 수정 */
	void modifyPyRefundRecon(PyRefundReconVO vo) throws Exception;

	/** 환급금지급 대사 삭제 */
	void removePyRefundRecon(PyRefundReconVO vo) throws Exception;

	/** 환급금지급 대사 상세조회 */
	PyRefundReconVO retrievePyRefundRecon(PyRefundReconVO vo) throws Exception;

	/** 환급금지급 대사 목록조회 */
	List<?> retrievePyRefundReconList(CmmDefaultVO searchVO) throws Exception;

	/** 환급금지급 대사 목록 건수 */
	int retrievePyRefundReconListCnt(CmmDefaultVO searchVO);

}
