package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApTransferFileNotiService;
import kr.co.nurilife.fis.ap.service.ApTransferFileNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ApTransferFileNotiServiceImpl.java
 * @Description : 이체파일 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     임재현         최초생성
 * @ 2019.08.20     권혁진         CSR-2019-0314 화면 항목 변경
 * @ 2020.12.05     장혜린         CSR-2020-0315 불필요 로그 정리
 * @ 2021.09.07     정수진         CSR-2021-0560 불필요 로그 정리
 * @ 2022.03.27     강민호         CSR-2022-0697 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apTransferFileNotiService")
public class ApTransferFileNotiServiceImpl extends EgovAbstractServiceImpl implements ApTransferFileNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApTransferFileNotiServiceImpl.class);

	/** ApTransferFileNotiDAO */
	@Resource(name = "apTransferFileNotiDAO")
	private ApTransferFileNotiDAO apTransferFileNotiDAO;

	/**
	 * 이체파일 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApTransferFileNoti(ApTransferFileNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		apTransferFileNotiDAO.insertApTransferFileNoti(vo);
		return vo.getTransferNo();
	}

	/**
	 * 이체파일 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApTransferFileNoti(ApTransferFileNotiVO vo) throws Exception {
		apTransferFileNotiDAO.updateApTransferFileNoti(vo);
	}

	/**
	 * 이체파일 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApTransferFileNoti(ApTransferFileNotiVO vo) throws Exception {
		apTransferFileNotiDAO.deleteApTransferFileNoti(vo);
	}

	/**
	 * 이체파일 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileNotiVO
	 * @return 조회한 이체파일 통지
	 * @exception Exception
	 */
	@Override
	public ApTransferFileNotiVO selectApTransferFileNoti(ApTransferFileNotiVO vo) throws Exception {
		ApTransferFileNotiVO resultVO = apTransferFileNotiDAO.selectApTransferFileNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이체파일 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApTransferFileNotiList(CmmDefaultVO searchVO) throws Exception {
		return apTransferFileNotiDAO.selectApTransferFileNotiList(searchVO);
	}

	/**
	 * 이체파일 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 통지 총 갯수
	 * @exception
	 */
	@Override
	public int selectApTransferFileNotiListTotCnt(CmmDefaultVO searchVO) {
		return apTransferFileNotiDAO.selectApTransferFileNotiListTotCnt(searchVO);
	}

}
