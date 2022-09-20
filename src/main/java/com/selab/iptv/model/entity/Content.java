package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "Contents")
public class Content {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "Name", nullable = false, length = 45)
    private String name;

    @Column(name = "Description", length = 300)
    private String description;

    @Column(name = "ContentType")
    private Integer contentType;

    @Column(name = "FilePath", length = 300)
    private String filePath;

    @Column(name = "ThumbFilePath", length = 300)
    private String thumbFilePath;

    @Column(name = "Url", length = 500)
    private String url;

    @Column(name = "Sec")
    private Integer sec;

    @Column(name = "size")
    private Integer size;

    @Column(name = "RegisterDate", nullable = false)
    private Instant registerDate;

//    @Column(name = "Temp1", length = 50)
//    private String temp1;

    @Column(name = "Temp2", length = 50)
    private String temp2;

    @Column(name = "Temp3", length = 50)
    private String temp3;

    @OneToMany(mappedBy = "content")
    private List<ContentsListItem> contentsListItems = new ArrayList<>();
}