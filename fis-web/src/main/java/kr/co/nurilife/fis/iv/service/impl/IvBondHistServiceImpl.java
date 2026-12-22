package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvBondHistService;
import kr.co.nurilife.fis.iv.service.IvBondHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : IvBondHistServiceImpl.java
 * @Description : 채권투자 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     신미경         최초생성
 * @ 2020.10.01     정수진         CSR-2020-0744 검색조건 기본값 변경
 * @ 2022.08.14     정수진         CSR-2022-0340 불필요 로그 정리
 * @ 2024.02.05     박지영         CSR-2024-0611 신규 상품 대응
 * @ 2024.07.18     조은비         CSR-2024-0001 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivBondHistService")
public class IvBondHistServiceImpl extends EgovAbstractServiceImpl implements IvBondHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvBondHistServiceImpl.class);

	/** IvBondHistDAO */
	@Resource(name = "ivBondHistDAO")
	private IvBondHistDAO ivBondHistDAO;

	/**
	 * 채권투자 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvBondHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvBondHist(IvBondHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ivBondHistDAO.insertIvBondHist(vo);
		return vo.getBondNo();
	}

	/**
	 * 채권투자 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvBondHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvBondHist(IvBondHistVO vo) throws Exception {
		ivBondHistDAO.updateIvBondHist(vo);
	}

	/**
	 * 채권투자 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvBondHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvBondHist(IvBondHistVO vo) throws Exception {
		ivBondHistDAO.deleteIvBondHist(vo);
	}

	/**
	 * 채권투자 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondHistVO
	 * @return 조회한 채권투자 변경이력
	 * @exception Exception
	 */
	@Override
	public IvBondHistVO selectIvBondHist(IvBondHistVO vo) throws Exception {
		IvBondHistVO resultVO = ivBondHistDAO.selectIvBondHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 채권투자 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvBondHistList(CmmDefaultVO searchVO) throws Exception {
		return ivBondHistDAO.selectIvBondHistList(searchVO);
	}

	/**
	 * 채권투자 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvBondHistListTotCnt(CmmDefaultVO searchVO) {
		return ivBondHistDAO.selectIvBondHistListTotCnt(searchVO);
	}

}
