package com.selab.iptv.model.entity;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;

import javax.persistence.*;
import javax.validation.constraints.Min;
import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "Content")
public class Content {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "Title", nullable = false, length = 45)
    private String title;

    @Column(name = "Description", length = 300)
    private String description;

    @Column(name = "Type")
    private String type;

    @Column(name = "Text")
    private String text;

    @Column(name = "FileName")
    private String fileName;

    @Column(name = "SavedPath")
    private String savedPath;

    @Column(name = "ThumbnailPath")
    private String thumbnailPath;

    @Column(name = "Sec")
    private Integer sec;

    @Min(value = 1, message = "첨부 파일의 크기가 잘못되었습니다.")
    @Column(name = "size")
    private Integer size;

    @Column(name = "RegisterDate", nullable = false)
    @CreatedDate
    private LocalDateTime registerDate;

}