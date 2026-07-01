package com.po.log.handler.convert;

import com.po.log.domain.dto.form.RequestLogFormDTO;
import com.po.log.domain.entity.RequestLog;
import com.po.log.domain.vo.RequestLogVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 操作日志记录 转换类接口
 */
@Mapper
public interface RequestLogConvert {
    RequestLogConvert INSTANCE = Mappers.getMapper(RequestLogConvert.class);

    /**
     * 操作日志记录 保存或更新参数转实体类
     * @param dto 保存或更新参数
     * @return 实体类
     */
     RequestLog requestLogFormDTOToRequestLog(RequestLogFormDTO dto);

    /**
    * 操作日志记录 实体类转VO
    * @return vo
    */
    RequestLogVO requestLogToRequestLogVO(RequestLog requestLog);

    /**
    * List数据转VO
    * @param list 数据列表
    * @return VO集合
    */
    List<RequestLogVO> listRequestLogToListVO(List<RequestLog> list);
}