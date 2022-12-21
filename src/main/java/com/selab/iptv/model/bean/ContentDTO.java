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

    private String name;

    private String description;

    private int contentType;  //todo 1:동영상, 2:image, 3:url

    private String filePath;

    private String thumbFilePath;

    private String url;
    private String text;

    private Integer sec;

    private Integer size ;

    private LocalDateTime registerDate;

    private String fileExtension;

    private String fileName;

    private String viewPageContentSize;

    public ContentDTO(Content content) {
        this.id = content.getId();
        this.name = content.getName();
        this.description = content.getDescription();
        this.contentType = content.getContentType();
        this.filePath = content.getFilePath();
        this.thumbFilePath = content.getThumbFilePath();
        this.url = content.getUrl();
        this.sec = content.getSec();
        this.viewPageContentSize = getNetFileSize(content.getSize());
        this.text = content.getText();
        this.registerDate = content.getRegisterDate();
        this.fileExtension=content.getFileExtension();
        this.fileName=content.getFileName();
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
