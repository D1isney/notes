package com.po.context.domain.dto;

public class XyPoint <X,Y>{

    private X x;
    private Y y;

    public XyPoint(X x, Y y) {
        this.x = x;
        this.y = y;
    }

    public XyPoint() {}

    public X getX() {
        return x;
    }

    public void setX(X x) {
        this.x = x;
    }

    public Y getY() {
        return y;
    }

    public void setY(Y y) {
        this.y = y;
    }

}
