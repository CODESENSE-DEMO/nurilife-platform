package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyRefundVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyRefundMapper.java
 * @Description : 환급금지급 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     서준호         최초생성
 * @ 2019.08.12     오지은         CSR-2019-0148 권한 체크 추가
 * @ 2021.06.05     조은비         CSR-2021-0698 개인정보 마스킹 적용
 * @ 2023.03.20     윤태식         CSR-2023-0881 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyRefundMapper")
public interface PyRefundMapper {

	/** 환급금지급 등록 */
	void registPyRefund(PyRefundVO vo) throws Exception;

	/** 환급금지급 수정 */
	void modifyPyRefund(PyRefundVO vo) throws Exception;

	/** 환급금지급 삭제 */
	void removePyRefund(PyRefundVO vo) throws Exception;

	/** 환급금지급 상세조회 */
	PyRefundVO retrievePyRefund(PyRefundVO vo) throws Exception;

	/** 환급금지급 목록조회 */
	List<?> retrievePyRefundList(CmmDefaultVO searchVO) throws Exception;

	/** 환급금지급 목록 건수 */
	int retrievePyRefundListCnt(CmmDefaultVO searchVO);

}
