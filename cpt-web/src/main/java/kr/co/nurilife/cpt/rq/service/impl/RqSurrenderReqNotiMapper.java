package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqSurrenderReqNotiMapper.java
 * @Description : 해약신청 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     최동욱         최초생성
 * @ 2021.06.16     장혜린         CSR-2021-0711 페이징 오류 수정
 * @ 2021.06.25     이정민         CSR-2021-0640 신규 상품 대응
 * @ 2022.08.10     황보람         CSR-2022-0021 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqSurrenderReqNotiMapper")
public interface RqSurrenderReqNotiMapper {

	/** 해약신청 통지 등록 */
	void registRqSurrenderReqNoti(RqSurrenderReqNotiVO vo) throws Exception;

	/** 해약신청 통지 수정 */
	void modifyRqSurrenderReqNoti(RqSurrenderReqNotiVO vo) throws Exception;

	/** 해약신청 통지 삭제 */
	void removeRqSurrenderReqNoti(RqSurrenderReqNotiVO vo) throws Exception;

	/** 해약신청 통지 상세조회 */
	RqSurrenderReqNotiVO retrieveRqSurrenderReqNoti(RqSurrenderReqNotiVO vo) throws Exception;

	/** 해약신청 통지 목록조회 */
	List<?> retrieveRqSurrenderReqNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 해약신청 통지 목록 건수 */
	int retrieveRqSurrenderReqNotiListCnt(CmmDefaultVO searchVO);

}
