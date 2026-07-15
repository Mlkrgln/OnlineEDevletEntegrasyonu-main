package org.entegrasyon.model.response;

import java.util.ArrayList;
import java.util.List;

public class BkmPaymentListCDTO extends BkmIslemSonucDTO {
    private int pageNumber;
    private int totalPageCount;
    private long totalPaymentCount;
    private List<BkmPaymentItemDTO> paymentList = new ArrayList<>();

    // Getter & Setter
    public int getPageNumber() { return pageNumber; }
    public void setPageNumber(int pageNumber) { this.pageNumber = pageNumber; }
    public int getTotalPageCount() { return totalPageCount; }
    public void setTotalPageCount(int totalPageCount) { this.totalPageCount = totalPageCount; }
    public long getTotalPaymentCount() { return totalPaymentCount; }
    public void setTotalPaymentCount(long totalPaymentCount) { this.totalPaymentCount = totalPaymentCount; }
    public List<BkmPaymentItemDTO> getPaymentList() { return paymentList; }
    public void setPaymentList(List<BkmPaymentItemDTO> paymentList) { this.paymentList = paymentList; }
}