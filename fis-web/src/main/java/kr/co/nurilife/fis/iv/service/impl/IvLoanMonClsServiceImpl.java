package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvLoanMonClsService;
import kr.co.nurilife.fis.iv.service.IvLoanMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : IvLoanMonClsServiceImpl.java
 * @Description : 대출자산 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     황보람         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivLoanMonClsService")
public class IvLoanMonClsServiceImpl extends EgovAbstractServiceImpl implements IvLoanMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvLoanMonClsServiceImpl.class);

	/** IvLoanMonClsDAO */
	@Resource(name = "ivLoanMonClsDAO")
	private IvLoanMonClsDAO ivLoanMonClsDAO;

	/**
	 * 대출자산 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvLoanMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvLoanMonCls(IvLoanMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ivLoanMonClsDAO.insertIvLoanMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 대출자산 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvLoanMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvLoanMonCls(IvLoanMonClsVO vo) throws Exception {
		ivLoanMonClsDAO.updateIvLoanMonCls(vo);
	}

	/**
	 * 대출자산 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvLoanMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvLoanMonCls(IvLoanMonClsVO vo) throws Exception {
		ivLoanMonClsDAO.deleteIvLoanMonCls(vo);
	}

	/**
	 * 대출자산 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanMonClsVO
	 * @return 조회한 대출자산 월마감
	 * @exception Exception
	 */
	@Override
	public IvLoanMonClsVO selectIvLoanMonCls(IvLoanMonClsVO vo) throws Exception {
		IvLoanMonClsVO resultVO = ivLoanMonClsDAO.selectIvLoanMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 대출자산 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvLoanMonClsList(CmmDefaultVO searchVO) throws Exception {
		return ivLoanMonClsDAO.selectIvLoanMonClsList(searchVO);
	}

	/**
	 * 대출자산 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvLoanMonClsListTotCnt(CmmDefaultVO searchVO) {
		return ivLoanMonClsDAO.selectIvLoanMonClsListTotCnt(searchVO);
	}

}
