package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.service.GvAccessGrantNotiService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GvAccessGrantNotiServiceImpl.java
 * @Description : 데이터권한 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.11     서준호         최초생성
 * @ 2018.02.02     최동욱         CSR-2018-0470 개인정보 마스킹 적용
 * @ 2019.10.04     박지영         CSR-2019-0843 신규 상품 대응
 * @ 2019.12.21     임재현         CSR-2019-0681 신규 상품 대응
 * @ 2024.05.03     권혁진         CSR-2024-0010 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("gvAccessGrantNotiService")
public class GvAccessGrantNotiServiceImpl extends EgovAbstractServiceImpl implements GvAccessGrantNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvAccessGrantNotiServiceImpl.class);

	/** GvAccessGrantNotiMapper */
	@Resource(name = "gvAccessGrantNotiMapper")
	private GvAccessGrantNotiMapper gvAccessGrantNotiMapper;

	/**
	 * 데이터권한 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvAccessGrantNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registGvAccessGrantNoti(GvAccessGrantNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		gvAccessGrantNotiMapper.registGvAccessGrantNoti(vo);
		return vo.getGrantNo();
	}

	/**
	 * 데이터권한 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvAccessGrantNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyGvAccessGrantNoti(GvAccessGrantNotiVO vo) throws Exception {
		gvAccessGrantNotiMapper.modifyGvAccessGrantNoti(vo);
	}

	/**
	 * 데이터권한 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvAccessGrantNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeGvAccessGrantNoti(GvAccessGrantNotiVO vo) throws Exception {
		gvAccessGrantNotiMapper.removeGvAccessGrantNoti(vo);
	}

	/**
	 * 데이터권한 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvAccessGrantNotiVO
	 * @return 조회한 데이터권한 통지
	 * @exception Exception
	 */
	@Override
	public GvAccessGrantNotiVO retrieveGvAccessGrantNoti(GvAccessGrantNotiVO vo) throws Exception {
		GvAccessGrantNotiVO resultVO = gvAccessGrantNotiMapper.retrieveGvAccessGrantNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 데이터권한 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveGvAccessGrantNotiList(CmmDefaultVO searchVO) throws Exception {
		return gvAccessGrantNotiMapper.retrieveGvAccessGrantNotiList(searchVO);
	}

	/**
	 * 데이터권한 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveGvAccessGrantNotiListCnt(CmmDefaultVO searchVO) {
		return gvAccessGrantNotiMapper.retrieveGvAccessGrantNotiListCnt(searchVO);
	}

}
