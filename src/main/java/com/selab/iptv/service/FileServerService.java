package com.selab.iptv.service;

import com.selab.iptv.model.bean.FileServerDTO;
import com.selab.iptv.model.entity.FileServer;

import java.util.Optional;

public interface FileServerService {
    void updateFileServerData(Long id,FileServerDTO dto);
    void delete(Long id);
    boolean isExist(String name);
    void addData(FileServerDTO dto);
    Optional<FileServer> getFileServer(long id);
    FileServerDTO getServerData();
}
