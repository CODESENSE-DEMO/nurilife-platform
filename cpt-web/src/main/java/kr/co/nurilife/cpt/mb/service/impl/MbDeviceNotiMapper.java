package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbDeviceNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbDeviceNotiMapper.java
 * @Description : 등록기기 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     윤태식         최초생성
 * @ 2019.07.18     신미경         CSR-2019-0576 정렬순서 변경
 * @ 2019.10.16     임재현         CSR-2019-0487 개인정보 마스킹 적용
 * @ 2020.05.27     장혜린         CSR-2020-0126 권한 체크 추가
 * @ 2024.11.26     박지영         CSR-2024-0265 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbDeviceNotiMapper")
public interface MbDeviceNotiMapper {

	/** 등록기기 통지 등록 */
	void registMbDeviceNoti(MbDeviceNotiVO vo) throws Exception;

	/** 등록기기 통지 수정 */
	void modifyMbDeviceNoti(MbDeviceNotiVO vo) throws Exception;

	/** 등록기기 통지 삭제 */
	void removeMbDeviceNoti(MbDeviceNotiVO vo) throws Exception;

	/** 등록기기 통지 상세조회 */
	MbDeviceNotiVO retrieveMbDeviceNoti(MbDeviceNotiVO vo) throws Exception;

	/** 등록기기 통지 목록조회 */
	List<?> retrieveMbDeviceNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 등록기기 통지 목록 건수 */
	int retrieveMbDeviceNotiListCnt(CmmDefaultVO searchVO);

}
