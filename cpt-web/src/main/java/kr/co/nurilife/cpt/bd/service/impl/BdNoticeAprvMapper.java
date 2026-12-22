package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdNoticeAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdNoticeAprvMapper.java
 * @Description : 공지사항 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     서준호         최초생성
 * @ 2019.05.14     권혁진         CSR-2019-0567 성능 개선(인덱스 힌트 추가)
 * @ 2019.11.15     서준호         CSR-2019-0687 개인정보 마스킹 적용
 * @ 2021.01.21     정수진         CSR-2021-0152 신규 상품 대응
 * @ 2023.05.14     박지영         CSR-2023-0038 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdNoticeAprvMapper")
public interface BdNoticeAprvMapper {

	/** 공지사항 결재 등록 */
	void registBdNoticeAprv(BdNoticeAprvVO vo) throws Exception;

	/** 공지사항 결재 수정 */
	void modifyBdNoticeAprv(BdNoticeAprvVO vo) throws Exception;

	/** 공지사항 결재 삭제 */
	void removeBdNoticeAprv(BdNoticeAprvVO vo) throws Exception;

	/** 공지사항 결재 상세조회 */
	BdNoticeAprvVO retrieveBdNoticeAprv(BdNoticeAprvVO vo) throws Exception;

	/** 공지사항 결재 목록조회 */
	List<?> retrieveBdNoticeAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 공지사항 결재 목록 건수 */
	int retrieveBdNoticeAprvListCnt(CmmDefaultVO searchVO);

}
