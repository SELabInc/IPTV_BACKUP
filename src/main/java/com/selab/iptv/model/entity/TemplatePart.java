package com.selab.iptv.model.entity;

import com.selab.iptv.model.bean.TemplatePartType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TemplatePart {

    @Id @GeneratedValue
    @Column(name = "Id")
    private Long id;

    @Enumerated(EnumType.STRING)
    private TemplatePartType templatePartType;

    @ElementCollection
    @CollectionTable(name = "TemplatePartContentIds",
            joinColumns = @JoinColumn(name = "Id"))
    private List<Long> contentIds = new ArrayList<>(); //컨텐츠값

    public void changeContentIds(List<Long> longs) {
        this.contentIds = longs;
    }
}
