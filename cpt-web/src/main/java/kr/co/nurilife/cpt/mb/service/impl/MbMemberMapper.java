package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbMemberVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbMemberMapper.java
 * @Description : 포털회원 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     서준호         최초생성
 * @ 2019.12.14     정수진         CSR-2019-0208 불필요 로그 정리
 * @ 2022.02.12     정수진         CSR-2022-0400 정렬순서 변경
 * @ 2024.11.26     장혜린         CSR-2024-0282 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbMemberMapper")
public interface MbMemberMapper {

	/** 포털회원 등록 */
	void registMbMember(MbMemberVO vo) throws Exception;

	/** 포털회원 수정 */
	void modifyMbMember(MbMemberVO vo) throws Exception;

	/** 포털회원 삭제 */
	void removeMbMember(MbMemberVO vo) throws Exception;

	/** 포털회원 상세조회 */
	MbMemberVO retrieveMbMember(MbMemberVO vo) throws Exception;

	/** 포털회원 목록조회 */
	List<?> retrieveMbMemberList(CmmDefaultVO searchVO) throws Exception;

	/** 포털회원 목록 건수 */
	int retrieveMbMemberListCnt(CmmDefaultVO searchVO);

}
