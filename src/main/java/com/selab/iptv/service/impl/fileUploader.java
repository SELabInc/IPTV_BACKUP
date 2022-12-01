package com.selab.iptv.service.impl;

import com.hierynomus.msdtyp.AccessMask;
import com.hierynomus.msfscc.FileAttributes;
import com.hierynomus.mssmb2.SMB2CreateDisposition;
import com.hierynomus.mssmb2.SMB2CreateOptions;
import com.hierynomus.mssmb2.SMB2ShareAccess;
import com.hierynomus.smbj.SMBClient;
import com.hierynomus.smbj.auth.AuthenticationContext;
import com.hierynomus.smbj.connection.Connection;
import com.hierynomus.smbj.io.InputStreamByteChunkProvider;
import com.hierynomus.smbj.session.Session;
import com.hierynomus.smbj.share.DiskShare;
import com.selab.iptv.model.entity.Content;
import com.selab.iptv.repository.ContentsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class fileUploader {

    @Value("${config.share-drive.auth.id}")
    private String shareDriveLoginId;

    @Value("${config.share-drive.auth.password}")
    private String shareDriveLoginPassword;


    @Value("${config.share-drive.address}")
    private String shareDriveAddress;

    @Value("${config.share-drive.domain}")
    private String shareDriveDomain;

    private final String SHARE_DRIVE_ROOT_DIRECTORY_IMAGES = "iptv-contents/images";
    private final String SHARE_DRIVE_ROOT_DIRECTORY_VIDEO = "iptv-contents/videos";
    private final String SHARE_DRIVE_ROOT_DIRECTORY_MP3 = "iptv-contents/mp3";

    private final ContentsRepository contentsRepository;

    public void saveImage(MultipartFile image, long returnId) throws IOException {
        if (!image.isEmpty()) {
            String[] splitFileName = image.getOriginalFilename().split("\\.");
            String fileExtension = splitFileName[(splitFileName.length) - 1];

            boolean isImage = fileExtension.equals("bmp") ||
                    fileExtension.equals("ico") ||
                    fileExtension.equals("jpg") ||
                    fileExtension.equals("JPG") ||
                    fileExtension.equals("png") ||
                    fileExtension.equals("PNG") ||
                    fileExtension.equals("jpeg") ||
                    fileExtension.equals("JPEG") ||
                    fileExtension.equals("GIF") ||
                    fileExtension.equals("gif");

            if (!isImage) {
                throw new IllegalArgumentException(String.format("file is not image format: %s", fileExtension));
            }
            String saveFileName = splitFileName[0]+"_"+returnId + "." + fileExtension;
            sendSaveRequestToShareDrive(image, SHARE_DRIVE_ROOT_DIRECTORY_IMAGES + "/" + saveFileName);

            Optional<Content> contentOptional = contentsRepository.findById(returnId);
            if(contentOptional.isPresent()){
                Content content = contentOptional.get();
                content.setFilePath(SHARE_DRIVE_ROOT_DIRECTORY_IMAGES +"/"+ saveFileName);
                content.setFileExtension(fileExtension);
                content.setSize((int) image.getSize());
                content.setFileName(saveFileName);
                contentsRepository.save(content);
            }
        } else {
            throw new IllegalArgumentException("file is Empty");
        }
    }

    public void saveVideo(MultipartFile video, long returnId) throws IOException {
        if (!video.isEmpty()) {
            String[] splitFileName = video.getOriginalFilename().split("\\.");
            String fileExtension = splitFileName[(splitFileName.length) - 1];

            boolean isVideo = fileExtension.equals("mp4") ||
                    fileExtension.equals("mov") ||
                    fileExtension.equals("wmv") ||
                    fileExtension.equals("mkv") ||
                    fileExtension.equals("avi") ||
                    fileExtension.equals("asf") ||
                    fileExtension.equals("vob");

            if (!isVideo) {
                throw new IllegalArgumentException(String.format("file is not video format: %s", fileExtension));
            }
            String saveFileName = splitFileName[0]+"_"+returnId + "." + fileExtension;
            sendSaveRequestToShareDrive(video, SHARE_DRIVE_ROOT_DIRECTORY_VIDEO +"/"+ saveFileName);

            Optional<Content> contentOptional = contentsRepository.findById(returnId);
            if(contentOptional.isPresent()){
                Content content = contentOptional.get();
                content.setFilePath(SHARE_DRIVE_ROOT_DIRECTORY_VIDEO +"/" + saveFileName);
                content.setFileExtension(fileExtension);
                content.setSize((int) video.getSize());
                content.setFileName(saveFileName);
                contentsRepository.save(content);
            }
        } else {
            throw new IllegalArgumentException("file is Empty");
        }
    }

    public void saveMp3(MultipartFile mp3, long returnId) throws IOException {
        if (!mp3.isEmpty()) {
            String[] splitFileName = mp3.getOriginalFilename().split("\\.");
            String fileExtension = splitFileName[(splitFileName.length) - 1];

            boolean isMp3 = fileExtension.equals("mp3");
            if (!isMp3) {
                throw new IllegalArgumentException(String.format("file is not video format: %s", fileExtension));
            }
            String saveFileName = splitFileName[0]+"_"+returnId + "." + fileExtension;
            sendSaveRequestToShareDrive(mp3, SHARE_DRIVE_ROOT_DIRECTORY_MP3 + "/" + saveFileName);

            Optional<Content> contentOptional = contentsRepository.findById(returnId);
            if(contentOptional.isPresent()){
                Content content = contentOptional.get();
                content.setFilePath(SHARE_DRIVE_ROOT_DIRECTORY_MP3 + "/" + saveFileName);
                content.setFileExtension(fileExtension);
                content.setSize((int) mp3.getSize());
                content.setFileName(saveFileName);
                contentsRepository.save(content);
            }
        } else {
            throw new IllegalArgumentException("file is Empty");
        }
    }

    private void sendSaveRequestToShareDrive(MultipartFile multipartFile, String path) {
        SMBClient client = new SMBClient();
        try (Connection connection = client.connect(shareDriveAddress)) {
            AuthenticationContext authenticationContext = new AuthenticationContext(shareDriveLoginId, shareDriveLoginPassword.toCharArray(), shareDriveDomain);
            Session session = connection.authenticate(authenticationContext);

            // Connect to Share
            try (DiskShare share = (DiskShare) session.connectShare(shareDriveDomain)) {
                try (com.hierynomus.smbj.share.File shareFile = share.openFile(
                        path,
                        EnumSet.of(AccessMask.GENERIC_WRITE),
                        EnumSet.of(FileAttributes.FILE_ATTRIBUTE_NORMAL),
                        EnumSet.of(SMB2ShareAccess.FILE_SHARE_WRITE),
                        SMB2CreateDisposition.FILE_OVERWRITE_IF,
                        EnumSet.noneOf(SMB2CreateOptions.class)
                )) {
                    int numberOfWriteByte = shareFile.write(new InputStreamByteChunkProvider(multipartFile.getInputStream()));
                    log.trace(String.format("share drive write file (size: %s Byte)", numberOfWriteByte));
                }
            }
        } catch (Exception e) {
            log.debug(String.format("save fail in share drive {shareDrive:%s | loginId:%s | password:%s | savePath:%s | fileName:%s | exception:%s}",
                    shareDriveAddress, shareDriveLoginId, shareDriveLoginPassword, path, multipartFile.getName(), e.getClass().getName())
            );

            throw new RuntimeException("save fail in share drive", e);
        }
    }

    public void deleteFileToShareDrive(String path) {
        SMBClient client = new SMBClient();
        try (Connection connection = client.connect(shareDriveAddress)) {
            AuthenticationContext authenticationContext = new AuthenticationContext(shareDriveLoginId, shareDriveLoginPassword.toCharArray(), shareDriveDomain);
            Session session = connection.authenticate(authenticationContext);
            if(path != null){
                try (DiskShare share = (DiskShare) session.connectShare(shareDriveDomain)) {
                    share.rm(path);
                }
            }
        } catch (Exception e) {
            log.debug(String.format("save fail in share drive {shareDrive:%s | loginId:%s | password:%s | savePath:%s | fileName:%s | exception:%s}",
                    shareDriveAddress, shareDriveLoginId, shareDriveLoginPassword, path, e.getClass().getName())
            );

            throw new RuntimeException("save fail in share drive", e);
        }
    }
}

