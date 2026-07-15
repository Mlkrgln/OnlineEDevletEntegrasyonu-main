package org.entegrasyon.entity;

import javax.persistence.*;

@Entity
@Table(name = "BkmOdemeParametre")
public class BkmOdemeParametre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "BkmOdemeId")
    private BkmOdeme bkmOdeme;

    @Column(name = "ParamKey")
    private String paramKey;

    @Column(name = "ParamValue")
    private String paramValue;
}