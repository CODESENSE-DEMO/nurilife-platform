package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtScriptHistService;
import kr.co.nurilife.ccs.ct.service.CtScriptHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtScriptHistServiceImpl.java
 * @Description : 상담스크립트 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     서준호         최초생성
 * @ 2014.09.04     임재현         CSR-2014-0144 컬럼 추가에 따른 수정
 * @ 2021.03.18     임재현         CSR-2021-0472 신규 상품 대응
 * @ 2021.05.24     권혁진         CSR-2021-0753 예외처리 보완
 * @ 2024.04.12     김성훈         CSR-2024-0843 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctScriptHistService")
public class CtScriptHistServiceImpl extends EgovAbstractServiceImpl implements CtScriptHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtScriptHistServiceImpl.class);

	/** CtScriptHistDAO */
	@Resource(name = "ctScriptHistDAO")
	private CtScriptHistDAO ctScriptHistDAO;

	/**
	 * 상담스크립트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtScriptHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtScriptHist(CtScriptHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctScriptHistDAO.insertCtScriptHist(vo);
		return vo.getScriptNo();
	}

	/**
	 * 상담스크립트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtScriptHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtScriptHist(CtScriptHistVO vo) throws Exception {
		ctScriptHistDAO.updateCtScriptHist(vo);
	}

	/**
	 * 상담스크립트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtScriptHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtScriptHist(CtScriptHistVO vo) throws Exception {
		ctScriptHistDAO.deleteCtScriptHist(vo);
	}

	/**
	 * 상담스크립트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptHistVO
	 * @return 조회한 상담스크립트 변경이력
	 * @exception Exception
	 */
	@Override
	public CtScriptHistVO selectCtScriptHist(CtScriptHistVO vo) throws Exception {
		CtScriptHistVO resultVO = ctScriptHistDAO.selectCtScriptHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담스크립트 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtScriptHistList(CmmDefaultVO searchVO) throws Exception {
		return ctScriptHistDAO.selectCtScriptHistList(searchVO);
	}

	/**
	 * 상담스크립트 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtScriptHistListTotCnt(CmmDefaultVO searchVO) {
		return ctScriptHistDAO.selectCtScriptHistListTotCnt(searchVO);
	}

}
