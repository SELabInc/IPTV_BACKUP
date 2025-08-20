package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.Content;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.text.DecimalFormat;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class ContentDTO {

    private Long id;
    private String title;
    private String type;
    private String description;
    private String text;
    private String fileName;
    private String savedPath;
    private String thumbnailPath;
    private Integer sec;
    private Integer size;
    private String resultSize;
    private LocalDateTime registerDate;
    private String url;
    private String thumbnailUrl;


    public ContentDTO(Content content) {
        this.id = content.getId();
        this.title = content.getTitle();
        this.type = content.getType();
        this.description = content.getDescription();
        this.text = content.getText();
        this.fileName = content.getFileName();
        this.savedPath = content.getSavedPath();
        this.thumbnailPath = content.getThumbnailPath();
        this.sec = content.getSec();
        this.size = content.getSize();
        this.resultSize = getNetFileSize(size);
        this.registerDate = content.getRegisterDate();
    }

    public String getNetFileSize(Integer size) {
        if(size != null){
            StringBuffer bytes = new StringBuffer();
            DecimalFormat format = new DecimalFormat("###.0");
            if (size >= 1024 * 1024 * 1024) {
                double i = (size / (1024.0 * 1024.0 * 1024.0));
                bytes.append(format.format(i)).append("GB");
            }
            else if (size >= 1024 * 1024) {
                double i = (size / (1024.0 * 1024.0));
                bytes.append(format.format(i)).append("MB");
            }
            else if (size >= 1024) {
                double i = (size / (1024.0));
                bytes.append(format.format(i)).append("KB");
            }
            else if (size < 1024) {
                if (size <= 0) {
                    bytes.append("0B");
                }
                else {
                    bytes.append(size).append("B");
                }
            }
            return bytes.toString();
        }
        return " - ";
    }
}
