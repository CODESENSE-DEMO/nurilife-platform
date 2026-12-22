package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactContractReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactContractReconMapper.java
 * @Description : 계약팩트 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     정수진         최초생성
 * @ 2018.07.01     임재현         CSR-2018-0641 성능 개선(인덱스 힌트 추가)
 * @ 2018.12.19     정수진         CSR-2018-0825 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactContractReconMapper")
public interface FtFactContractReconMapper {

	/** 계약팩트 대사 등록 */
	void registFtFactContractRecon(FtFactContractReconVO vo) throws Exception;

	/** 계약팩트 대사 수정 */
	void modifyFtFactContractRecon(FtFactContractReconVO vo) throws Exception;

	/** 계약팩트 대사 삭제 */
	void removeFtFactContractRecon(FtFactContractReconVO vo) throws Exception;

	/** 계약팩트 대사 상세조회 */
	FtFactContractReconVO retrieveFtFactContractRecon(FtFactContractReconVO vo) throws Exception;

	/** 계약팩트 대사 목록조회 */
	List<?> retrieveFtFactContractReconList(CmmDefaultVO searchVO) throws Exception;

	/** 계약팩트 대사 목록 건수 */
	int retrieveFtFactContractReconListCnt(CmmDefaultVO searchVO);

}
