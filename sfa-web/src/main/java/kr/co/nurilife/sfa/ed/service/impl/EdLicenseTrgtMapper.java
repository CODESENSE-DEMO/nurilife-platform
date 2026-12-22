package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdLicenseTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdLicenseTrgtMapper.java
 * @Description : 판매자격 처리대상 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     장혜린         최초생성
 * @ 2018.12.16     권혁진         CSR-2018-0839 금감원 지적사항 반영
 * @ 2019.01.19     최동욱         CSR-2019-0479 차세대 전환 대응
 * @ 2021.11.04     정수진         CSR-2021-0314 예외처리 보완
 * @ 2021.11.17     임재현         CSR-2021-0829 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edLicenseTrgtMapper")
public interface EdLicenseTrgtMapper {

	/** 판매자격 처리대상 등록 */
	void registEdLicenseTrgt(EdLicenseTrgtVO vo) throws Exception;

	/** 판매자격 처리대상 수정 */
	void modifyEdLicenseTrgt(EdLicenseTrgtVO vo) throws Exception;

	/** 판매자격 처리대상 삭제 */
	void removeEdLicenseTrgt(EdLicenseTrgtVO vo) throws Exception;

	/** 판매자격 처리대상 상세조회 */
	EdLicenseTrgtVO retrieveEdLicenseTrgt(EdLicenseTrgtVO vo) throws Exception;

	/** 판매자격 처리대상 목록조회 */
	List<?> retrieveEdLicenseTrgtList(CmmDefaultVO searchVO) throws Exception;

	/** 판매자격 처리대상 목록 건수 */
	int retrieveEdLicenseTrgtListCnt(CmmDefaultVO searchVO);

}
