package org.entegrasyon.model;

public class MakbuzNoInfo {
    int makbuzNo;
    String makbuzSeri;

    public MakbuzNoInfo(int makbuzNo, String makbuzSeri) {
        this.makbuzNo = makbuzNo;
        this.makbuzSeri = makbuzSeri;
    }

    public String getMakbuzSeri() {
        return makbuzSeri;
    }

    public void setMakbuzSeri(String makbuzSeri) {
        this.makbuzSeri = makbuzSeri;
    }

    public int getMakbuzNo() {
        return makbuzNo;
    }

    public void setMakbuzNo(int makbuzNo) {
        this.makbuzNo = makbuzNo;
    }
}
