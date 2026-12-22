package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvFundMonClsService;
import kr.co.nurilife.fis.iv.service.IvFundMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : IvFundMonClsServiceImpl.java
 * @Description : 수익증권 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     조은비         최초생성
 * @ 2024.08.20     임재현         CSR-2024-0755 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivFundMonClsService")
public class IvFundMonClsServiceImpl extends EgovAbstractServiceImpl implements IvFundMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvFundMonClsServiceImpl.class);

	/** IvFundMonClsDAO */
	@Resource(name = "ivFundMonClsDAO")
	private IvFundMonClsDAO ivFundMonClsDAO;

	/**
	 * 수익증권 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvFundMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvFundMonCls(IvFundMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ivFundMonClsDAO.insertIvFundMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 수익증권 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvFundMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvFundMonCls(IvFundMonClsVO vo) throws Exception {
		ivFundMonClsDAO.updateIvFundMonCls(vo);
	}

	/**
	 * 수익증권 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvFundMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvFundMonCls(IvFundMonClsVO vo) throws Exception {
		ivFundMonClsDAO.deleteIvFundMonCls(vo);
	}

	/**
	 * 수익증권 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundMonClsVO
	 * @return 조회한 수익증권 월마감
	 * @exception Exception
	 */
	@Override
	public IvFundMonClsVO selectIvFundMonCls(IvFundMonClsVO vo) throws Exception {
		IvFundMonClsVO resultVO = ivFundMonClsDAO.selectIvFundMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수익증권 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvFundMonClsList(CmmDefaultVO searchVO) throws Exception {
		return ivFundMonClsDAO.selectIvFundMonClsList(searchVO);
	}

	/**
	 * 수익증권 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvFundMonClsListTotCnt(CmmDefaultVO searchVO) {
		return ivFundMonClsDAO.selectIvFundMonClsListTotCnt(searchVO);
	}

}
