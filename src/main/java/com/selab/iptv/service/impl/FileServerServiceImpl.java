package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.FileServerDTO;
import com.selab.iptv.model.entity.FileServer;
import com.selab.iptv.repository.FileServerRepository;
import com.selab.iptv.service.FileServerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class FileServerServiceImpl implements FileServerService {
    private final FileServerRepository fileServerRepository;
    @Override
    public Page<FileServerDTO> getAllBroadcastServerDTOList(Pageable pageable) {
        return fileServerRepository.findAll(pageable).map(fileServer -> new FileServerDTO(fileServer));
    }

    @Override
    public FileServerDTO getBroadcastServer(Long id) {
        FileServer fileServer = fileServerRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("server(id: %s) not exist", id))
        );
        return new FileServerDTO(fileServer);
    }

    @Override
    @Transactional
    public void updateFileServerData(Long id, FileServerDTO dto) {
        Optional<FileServer> fileServerOptional = fileServerRepository.findById(id);
        if(fileServerOptional.isPresent()){
            FileServer fileServer = fileServerOptional.get();
            fileServer.setDescription(dto.getDescription());
            fileServer.setIp(dto.getIp());
            fileServer.setGateway(dto.getGateway());
            fileServer.setSubNetMask(dto.getSubNetMask());
            fileServer.setCommandPort(dto.getCommandPort());
            fileServer.setDataPort(dto.getDataPort());
            fileServer.setRegisterDate(LocalDateTime.now());
        }else{
            log.error(String.format(" update fail: fileServer(id:%s) not found", id));
        }
    }

    @Override
    public void delete(Long id) {
        fileServerRepository.deleteById(id);
    }

    @Override
    public boolean isExist(String name) {
        return fileServerRepository.findByName(name).isPresent();
    }

    @Override
    public void addData(FileServerDTO dto) {
        FileServer fileServer = DTOToEntity(dto);
        fileServer.setRegisterDate(LocalDateTime.now());
        fileServerRepository.save(fileServer);
    }

    @Override
    public Optional<FileServer> getFileServer(long id) {
        return fileServerRepository.findById(id);
    }

    @Override
    public FileServerDTO getServerData() {
        if (!fileServerRepository.findAll().isEmpty()) {
            FileServer fileServer = fileServerRepository.findAll().get(0);
            return new FileServerDTO(fileServer);
        }
        return new FileServerDTO();
    }

    FileServer DTOToEntity(FileServerDTO dto) {
        FileServer fileServer = new FileServer().builder()
                .name(dto.getName()).description(dto.getDescription()).ip(dto.getIp())
                .gateway(dto.getGateway()).subNetMask(dto.getSubNetMask()).commandPort(dto.getCommandPort())
                .dataPort(dto.getDataPort()).build();
        return fileServer;
    }
}
