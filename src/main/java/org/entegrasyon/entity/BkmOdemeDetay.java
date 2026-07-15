package org.entegrasyon.entity;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "BkmOdemeDetay", schema = "dbo")
public class BkmOdemeDetay {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "BkmOdemeId")
    private BkmOdeme bkmOdeme;

    @Column(name = "TahakkukRecordId")
    private Long tahakkukRecordId;

    @Column(name = "AnaPara", precision = 18, scale = 2)
    private BigDecimal anaPara;

    @Column(name = "GecikmeTutari", precision = 18, scale = 2)
    private BigDecimal gecikmeTutari;

    @Column(name = "Tutar", precision = 18, scale = 2)
    private BigDecimal tutar;

    // getter setter

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BkmOdeme getBkmOdeme() {
        return bkmOdeme;
    }

    public void setBkmOdeme(BkmOdeme bkmOdeme) {
        this.bkmOdeme = bkmOdeme;
    }

    public Long getTahakkukRecordId() {
        return tahakkukRecordId;
    }

    public void setTahakkukRecordId(Long tahakkukRecordId) {
        this.tahakkukRecordId = tahakkukRecordId;
    }

    public BigDecimal getAnaPara() {
        return anaPara;
    }

    public void setAnaPara(BigDecimal anaPara) {
        this.anaPara = anaPara;
    }

    public BigDecimal getGecikmeTutari() {
        return gecikmeTutari;
    }

    public void setGecikmeTutari(BigDecimal gecikmeTutari) {
        this.gecikmeTutari = gecikmeTutari;
    }

    public BigDecimal getTutar() {
        return tutar;
    }

    public void setTutar(BigDecimal tutar) {
        this.tutar = tutar;
    }
}


