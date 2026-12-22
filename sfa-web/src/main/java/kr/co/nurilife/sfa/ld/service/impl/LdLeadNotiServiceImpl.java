package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdLeadNotiService;
import kr.co.nurilife.sfa.ld.service.LdLeadNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : LdLeadNotiServiceImpl.java
 * @Description : 가망고객 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     윤태식         최초생성
 * @ 2017.09.23     황보람         CSR-2017-0163 검색조건 기본값 변경
 * @ 2017.10.09     김성훈         CSR-2017-0349 정렬순서 변경
 * @ 2020.12.01     장혜린         CSR-2020-0239 검색조건 기본값 변경
 * @ 2023.12.16     황보람         CSR-2023-0129 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldLeadNotiService")
public class LdLeadNotiServiceImpl extends EgovAbstractServiceImpl implements LdLeadNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdLeadNotiServiceImpl.class);

	/** LdLeadNotiMapper */
	@Resource(name = "ldLeadNotiMapper")
	private LdLeadNotiMapper ldLeadNotiMapper;

	/**
	 * 가망고객 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdLeadNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdLeadNoti(LdLeadNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ldLeadNotiMapper.registLdLeadNoti(vo);
		return vo.getLeadNo();
	}

	/**
	 * 가망고객 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdLeadNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdLeadNoti(LdLeadNotiVO vo) throws Exception {
		ldLeadNotiMapper.modifyLdLeadNoti(vo);
	}

	/**
	 * 가망고객 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdLeadNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdLeadNoti(LdLeadNotiVO vo) throws Exception {
		ldLeadNotiMapper.removeLdLeadNoti(vo);
	}

	/**
	 * 가망고객 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdLeadNotiVO
	 * @return 조회한 가망고객 통지
	 * @exception Exception
	 */
	@Override
	public LdLeadNotiVO retrieveLdLeadNoti(LdLeadNotiVO vo) throws Exception {
		LdLeadNotiVO resultVO = ldLeadNotiMapper.retrieveLdLeadNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가망고객 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdLeadNotiList(CmmDefaultVO searchVO) throws Exception {
		return ldLeadNotiMapper.retrieveLdLeadNotiList(searchVO);
	}

	/**
	 * 가망고객 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdLeadNotiListCnt(CmmDefaultVO searchVO) {
		return ldLeadNotiMapper.retrieveLdLeadNotiListCnt(searchVO);
	}

}
