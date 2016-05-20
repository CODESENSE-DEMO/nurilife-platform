package kr.co.nurilife.nbs.rc.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.rc.service.RcAutoTransferVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RcAutoTransferMapper.java
 * @Description : 자동이체 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.23     장혜린         최초생성
 * @ 2017.08.06     오지은         CSR-2017-0821 성능 개선(인덱스 힌트 추가)
 * @ 2021.07.24     장혜린         CSR-2021-0074 신규 상품 대응
 * @ 2024.08.14     조은비         CSR-2024-0884 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2016.05.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rcAutoTransferMapper")
public interface RcAutoTransferMapper {

	/** 자동이체 등록 */
	void registRcAutoTransfer(RcAutoTransferVO vo) throws Exception;

	/** 자동이체 수정 */
	void modifyRcAutoTransfer(RcAutoTransferVO vo) throws Exception;

	/** 자동이체 삭제 */
	void removeRcAutoTransfer(RcAutoTransferVO vo) throws Exception;

	/** 자동이체 상세조회 */
	RcAutoTransferVO retrieveRcAutoTransfer(RcAutoTransferVO vo) throws Exception;

	/** 자동이체 목록조회 */
	List<?> retrieveRcAutoTransferList(CmmDefaultVO searchVO) throws Exception;

	/** 자동이체 목록 건수 */
	int retrieveRcAutoTransferListCnt(CmmDefaultVO searchVO);

}
