package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dq.service.DqQualityResultNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DqQualityResultNotiMapper.java
 * @Description : 품질점검결과 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     김성훈         최초생성
 * @ 2018.05.14     윤태식         CSR-2018-0517 페이징 오류 수정
 * @ 2018.06.16     신미경         CSR-2018-0676 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dqQualityResultNotiMapper")
public interface DqQualityResultNotiMapper {

	/** 품질점검결과 통지 등록 */
	void registDqQualityResultNoti(DqQualityResultNotiVO vo) throws Exception;

	/** 품질점검결과 통지 수정 */
	void modifyDqQualityResultNoti(DqQualityResultNotiVO vo) throws Exception;

	/** 품질점검결과 통지 삭제 */
	void removeDqQualityResultNoti(DqQualityResultNotiVO vo) throws Exception;

	/** 품질점검결과 통지 상세조회 */
	DqQualityResultNotiVO retrieveDqQualityResultNoti(DqQualityResultNotiVO vo) throws Exception;

	/** 품질점검결과 통지 목록조회 */
	List<?> retrieveDqQualityResultNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 품질점검결과 통지 목록 건수 */
	int retrieveDqQualityResultNotiListCnt(CmmDefaultVO searchVO);

}
