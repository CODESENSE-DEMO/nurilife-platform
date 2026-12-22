package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyRefundErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyRefundErrMapper.java
 * @Description : 환급금지급 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     장혜린         최초생성
 * @ 2020.11.08     권혁진         CSR-2020-0626 컬럼 추가에 따른 수정
 * @ 2023.11.13     조은비         CSR-2023-0258 컬럼 추가에 따른 수정
 * @ 2024.03.08     정수진         CSR-2024-0002 권한 체크 추가
 * @ 2024.11.20     한승우         CSR-2024-0142 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyRefundErrMapper")
public interface PyRefundErrMapper {

	/** 환급금지급 오류 등록 */
	void registPyRefundErr(PyRefundErrVO vo) throws Exception;

	/** 환급금지급 오류 수정 */
	void modifyPyRefundErr(PyRefundErrVO vo) throws Exception;

	/** 환급금지급 오류 삭제 */
	void removePyRefundErr(PyRefundErrVO vo) throws Exception;

	/** 환급금지급 오류 상세조회 */
	PyRefundErrVO retrievePyRefundErr(PyRefundErrVO vo) throws Exception;

	/** 환급금지급 오류 목록조회 */
	List<?> retrievePyRefundErrList(CmmDefaultVO searchVO) throws Exception;

	/** 환급금지급 오류 목록 건수 */
	int retrievePyRefundErrListCnt(CmmDefaultVO searchVO);

}
