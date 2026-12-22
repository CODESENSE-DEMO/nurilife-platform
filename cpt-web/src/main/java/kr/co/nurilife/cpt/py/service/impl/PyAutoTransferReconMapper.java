package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyAutoTransferReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyAutoTransferReconMapper.java
 * @Description : 자동이체신청 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     황보람         최초생성
 * @ 2020.06.24     조은비         CSR-2020-0666 성능 개선(인덱스 힌트 추가)
 * @ 2022.12.11     한승우         CSR-2022-0828 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyAutoTransferReconMapper")
public interface PyAutoTransferReconMapper {

	/** 자동이체신청 대사 등록 */
	void registPyAutoTransferRecon(PyAutoTransferReconVO vo) throws Exception;

	/** 자동이체신청 대사 수정 */
	void modifyPyAutoTransferRecon(PyAutoTransferReconVO vo) throws Exception;

	/** 자동이체신청 대사 삭제 */
	void removePyAutoTransferRecon(PyAutoTransferReconVO vo) throws Exception;

	/** 자동이체신청 대사 상세조회 */
	PyAutoTransferReconVO retrievePyAutoTransferRecon(PyAutoTransferReconVO vo) throws Exception;

	/** 자동이체신청 대사 목록조회 */
	List<?> retrievePyAutoTransferReconList(CmmDefaultVO searchVO) throws Exception;

	/** 자동이체신청 대사 목록 건수 */
	int retrievePyAutoTransferReconListCnt(CmmDefaultVO searchVO);

}
