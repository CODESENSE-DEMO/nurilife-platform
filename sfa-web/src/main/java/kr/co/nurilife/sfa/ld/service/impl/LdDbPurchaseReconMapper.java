package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdDbPurchaseReconMapper.java
 * @Description : DB구매 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.07     박지영         최초생성
 * @ 2019.04.06     서준호         CSR-2019-0292 페이징 오류 수정
 * @ 2019.07.19     박지영         CSR-2019-0230 차세대 전환 대응
 * @ 2020.05.28     최동욱         CSR-2020-0210 불필요 로그 정리
 * @ 2021.08.25     최동욱         CSR-2021-0811 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldDbPurchaseReconMapper")
public interface LdDbPurchaseReconMapper {

	/** DB구매 대사 등록 */
	void registLdDbPurchaseRecon(LdDbPurchaseReconVO vo) throws Exception;

	/** DB구매 대사 수정 */
	void modifyLdDbPurchaseRecon(LdDbPurchaseReconVO vo) throws Exception;

	/** DB구매 대사 삭제 */
	void removeLdDbPurchaseRecon(LdDbPurchaseReconVO vo) throws Exception;

	/** DB구매 대사 상세조회 */
	LdDbPurchaseReconVO retrieveLdDbPurchaseRecon(LdDbPurchaseReconVO vo) throws Exception;

	/** DB구매 대사 목록조회 */
	List<?> retrieveLdDbPurchaseReconList(CmmDefaultVO searchVO) throws Exception;

	/** DB구매 대사 목록 건수 */
	int retrieveLdDbPurchaseReconListCnt(CmmDefaultVO searchVO);

}
