package com.po.context.common.strategy.code;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.po.context.common.exception.RRException;
import com.po.context.constant.CharacterConstants;
import com.po.context.constant.DateConstant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Date;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

public abstract class AbstractTimeCodeGeneratorStrategy implements TimeCodeGeneratorStrategy {

    private final Logger log = LoggerFactory.getLogger(getClass());

    private final AtomicLong index = new AtomicLong(0L);

    private volatile boolean init = false;

    private final Object LOCK = new Object();

    private volatile String today = DateUtil.format(DateUtil.date(), DateConstant.DATE_PATTERN);

    @Override
    public String generator() {
        String oldToday = today;
        String now = DateUtil.format(DateUtil.date(), DateConstant.DATE_PATTERN);
        if(!init || !now.equals(oldToday)) {
            synchronized (LOCK) {
                oldToday = today;
                if(!init ||  !now.equals(oldToday)){
                    index.set(init());
                    init = true;
                    today = now;
                }
            }
        }
        return code(indexIncrement());
    }

    protected Format getFormat(){
        Format format = format();
        if(format == null) throw new RRException("format not null!");
        return format;
    }

    /**
     * 格式
     * 比如某个时间为:2022-09-17
     * code的格式是:20220917,还是:220917
     * @return
     */
    protected Format format(){
        return Format.yyyyMMdd;
    }

    protected long indexIncrement(){
        return index.incrementAndGet();
    }

    private String code(long index) {
        String yyMMdd = DateUtil.format(new Date(), getFormat().toString());
        StringBuilder builder = new StringBuilder(yyMMdd);
        if(needDot()){
            builder.append(CharacterConstants.POINT);
        }
        String strIndex = String.valueOf(index);
        for (int i = strIndex.length(); i < suffixLength(); i++) {
            builder.append(0);
        }
        return builder.append(index).toString();
    }

    /**
     * 日期和数字是否要句号隔开
     * @return
     */
    protected boolean needDot(){
        return false;
    }

    /**
     * 最小长度大小,比如:初始化的大小为1,那么需要在前面填充多少个0，
     *     2代表一个0,则为:01,3代表2个0为:001
     *     如果小于等于1则不会填充
     * @return
     */
    protected int suffixLength(){
        return 2;
    }

    protected void reset(){
        long l = index.get();
        while (!index.compareAndSet(l,0)) {
            l = index.get();
        }
    }

    protected int init(){
        String lastCode = lastCode();
        int index = 0;
        log.info("lastCode:{}", lastCode);
        if(!StrUtil.isEmpty(lastCode)){
            try {
                index = lastCode.contains(CharacterConstants.POINT) ? Integer.valueOf(lastCode.split("\\.")[1]) : Integer.valueOf(Objects.equals(lastCode.substring(getFormat().toString().length()), "") ? "0" : lastCode.substring(getFormat().toString().length()));
            } catch (Exception e) {
                log.error("code index init fail.lastCode{}",lastCode,e);
                e.printStackTrace();
            }
        }
        return index;
    }

    protected abstract String lastCode();

}
