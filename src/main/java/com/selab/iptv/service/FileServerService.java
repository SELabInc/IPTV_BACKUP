package com.selab.iptv.service;

import com.selab.iptv.model.bean.FileServerDTO;
import com.selab.iptv.model.entity.FileServer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface FileServerService {
    Page<FileServerDTO> getAllBroadcastServerDTOList(Pageable pageable);
    FileServerDTO getBroadcastServer(Long id);
    void updateFileServerData(Long id,FileServerDTO dto);
    void delete(Long id);
    boolean isExist(String name);
    void addData(FileServerDTO dto);
    Optional<FileServer> getFileServer(long id);
}
