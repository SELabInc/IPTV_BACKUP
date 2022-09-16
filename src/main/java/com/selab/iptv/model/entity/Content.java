package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;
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
    private int contentType;  //todo 1:동영상, 2:image, 3:url

    @Column(name = "FilePath", length = 300)
    private String filePath;

    @Column(name = "ThumbFilePath", length = 300)
    private String thumbFilePath;

    @Column(name = "Url", length = 500)
    private String url;

    @Column(name = "Sec")
    private int sec;

    @Column(name = "size")
    private int size;

    @Column(name = "RegisterDate", nullable = false)
    private LocalDateTime registerDate;

    @Column(name = "Temp1", length = 50)
    private String temp1;

    @Column(name = "Temp2", length = 50)
    private String temp2;

    @Column(name = "Temp3", length = 50)
    private String temp3;

    @OneToMany(mappedBy = "content")
    private List<ContentsListItem> contentsListItems = new ArrayList<>();
}