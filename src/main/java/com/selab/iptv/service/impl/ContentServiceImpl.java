package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.ContentDTO;
import com.selab.iptv.model.bean.ContentWrapper;
import com.selab.iptv.model.entity.Content;
import com.selab.iptv.repository.ContentRepository;
import com.selab.iptv.service.ContentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jcodec.api.FrameGrab;
import org.jcodec.api.JCodecException;
import org.jcodec.common.io.NIOUtils;
import org.jcodec.common.model.Picture;
import org.jcodec.scale.AWTUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static java.time.LocalDateTime.now;

@Service
@Slf4j
@RequiredArgsConstructor
public class ContentServiceImpl implements ContentService {

    @Value("${upload.location}")
    private String uploadPath;

    private final String SHARE_DRIVE_ROOT_DIRECTORY_IMAGES = "images";
    private final String SHARE_DRIVE_ROOT_DIRECTORY_VIDEO = "videos";
    private final String SHARE_DRIVE_ROOT_DIRECTORY_MP3 = "mp3";

    private final String IMAGE_TYPE = "image";
    private final String VIDEO_TYPE = "video";
    private final String MP3_TYPE = "mp3";

    private final String IMAGES_URL_PREFIX = "/contents/images/";
    private final String VIDEO_THUMBNAIL_URL_PREFIX = "/contents/videos/thumbnail/";

    private final ContentRepository contentRepository;

    public List<File> uploadFiles(List<MultipartFile> files, ContentDTO dto) throws IOException {
        List<File> result = new ArrayList<>();

        for (MultipartFile file : files) {
            if (file != null) {
                InputStream inputStream = file.getInputStream();
                String fileName = file.getOriginalFilename();
                File savedFile = uploadFile(inputStream, fileName, dto);
                result.add(savedFile);
            } else {
                result.add(null);
            }
        }

        return result;
    }

    public File uploadFile(InputStream inputStream, String fileName, ContentDTO dto) throws IOException {
        String dailySavedPath = getDailySavedPath(dto.getType());
        boolean fileExists = (inputStream != null) && (inputStream.available() > 0);
        File savedFilePath = null;

        if (fileExists) {
            savedFilePath = saveFile(inputStream, fileName, dailySavedPath);
            if (isVideoFile(dto.getType())) {
                createVideoThumbnail(savedFilePath.toPath(), dailySavedPath);
            }
        }

        Content content = createContent(dto, savedFilePath, dailySavedPath, fileExists);
        contentRepository.save(content);

        return savedFilePath;
    }

    private Content createContent(ContentDTO dto, File savedFilePath, String dailySavedPath, boolean fileExists) {
        Content.ContentBuilder contentBuilder = Content.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .type(dto.getType())
                .text(dto.getText())
                .registerDate(now());

        if (fileExists) {
            int fileSize = (int) savedFilePath.length();
            String fileName = savedFilePath.getName();

            int uploadIndex = dailySavedPath.indexOf("/upload");
            if (uploadIndex >= 0) {
                dailySavedPath = dailySavedPath.substring(uploadIndex);
            }

            contentBuilder
                    .fileName(fileName)
                    .savedPath(dailySavedPath)
                    .sec(dto.getSec())
                    .size(fileSize);

            if (dto.getType().equals(VIDEO_TYPE)) {
                String thumbnailPath = getThumbnailPath(savedFilePath.toPath(), dailySavedPath);
                contentBuilder.thumbnailPath(thumbnailPath);
            }
        }

        return contentBuilder.build();
    }

    private File saveFile(InputStream inputStream, String fileName, String dailySavedPath) throws IOException {
        if (inputStream == null) {
            return null;
        }

        File folder = new File(dailySavedPath);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        Path filePath = Paths.get(dailySavedPath, fileName);
        Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);

        return filePath.toFile();
    }

    private String getDailySavedPath(String fileType) {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");

        StringBuilder pathBuilder = new StringBuilder();
        pathBuilder.append(uploadPath);

        if (fileType.equals(IMAGE_TYPE)) {
            pathBuilder.append(SHARE_DRIVE_ROOT_DIRECTORY_IMAGES);
        } else if (fileType.equals(VIDEO_TYPE)) {
            pathBuilder.append(SHARE_DRIVE_ROOT_DIRECTORY_VIDEO);
        } else if (fileType.equals(MP3_TYPE)) {
            pathBuilder.append(SHARE_DRIVE_ROOT_DIRECTORY_MP3);
        }

        pathBuilder.append('/').append(dateFormatter.format(currentDate));

        return pathBuilder.toString();
    }

    private void createVideoThumbnail(Path videoFilePath, String dailySavedPath) throws IOException {
        Path thumbnailFolderPath = Paths.get(dailySavedPath, "thumbnail");
        Files.createDirectories(thumbnailFolderPath);

        String thumbnailFileName = getThumbnailFileName(videoFilePath);
        Path thumbnailFilePath = thumbnailFolderPath.resolve(thumbnailFileName);

        File videoFile = videoFilePath.toFile();
        File thumbnailFile = thumbnailFilePath.toFile();

        generateThumbnailImage(videoFile, thumbnailFile);
    }

    private void generateThumbnailImage(File videoFile, File thumbnailFile) throws IOException {
        FrameGrab grab = null;
        try {
            grab = FrameGrab.createFrameGrab(NIOUtils.readableFileChannel(String.valueOf(videoFile)));
        } catch (JCodecException e) {
        }
        Picture thumbnailImage = grab.getNativeFrame();

        BufferedImage bufferedImage = AWTUtil.toBufferedImage(thumbnailImage);
        ImageIO.write(bufferedImage, "jpg", thumbnailFile);
    }

    private String getThumbnailFileName(Path videoFilePath) {
        String originalFileName = videoFilePath.getFileName().toString();
        String thumbnailFileName = originalFileName.substring(0, originalFileName.lastIndexOf(".")) + "_thumbnail.jpg";
        return thumbnailFileName;
    }

    private String getThumbnailPath(Path videoFilePath, String dailySavedPath) {
        String thumbnailFileName = getThumbnailFileName(videoFilePath);
        String thumbnailPath = dailySavedPath + "/thumbnail/" + thumbnailFileName;
        return thumbnailPath;
    }

    private boolean isVideoFile(String type) {
        return type != null && type.equalsIgnoreCase(VIDEO_TYPE);
    }

    @Override
    public boolean isExist(String name) {
        return contentRepository.findByTitle(name).isPresent();
    }

    @Override
    public Page<ContentDTO> getAllContentNotInMp3(Pageable pageable) {
        List<Content> byContentTypeNotIn = contentRepository.findByTypeNotIn(Arrays.asList("Mp3"));
        Page<Content> notInMp3TypePage = new PageImpl<>(byContentTypeNotIn, pageable, byContentTypeNotIn.size());
        return notInMp3TypePage.map(contentData -> new ContentDTO(contentData));
    }

    @Override
    public Page<ContentDTO> getAllContent(Pageable pageable) {
        Page<Content> contents = contentRepository.findAllBy(pageable);
        return contents.map(contentData -> new ContentDTO(contentData));
    }

    @Override
    public ContentDTO getContentData(Long id) {
        Optional<Content> optionalContent = contentRepository.findById(id);
        ContentDTO result;
        if (!optionalContent.isPresent()) {
            return new ContentDTO();
        } else {
            result = this.entityToDTO(optionalContent.get());

            String uploadPath = this.getDailySavedPath(result.getType());
            if (this.isVideoFile(result.getType())) {
                String url = VIDEO_THUMBNAIL_URL_PREFIX + result.getId();
                result.setThumbnailUrl(url);
            } else if (result.getType().equals(IMAGE_TYPE)) {
                String url = IMAGES_URL_PREFIX + result.getId();
                result.setUrl(url);
            } else {
                // TODO 다른 타입 처리 추가 필요
                log.warn("Content type is not image or video. type: {}", result.getType());
            }
        }

        return result;
    }

    // FIXME bhjung: 미사용 매서드로 보임 인터페이스에도 선언되어있지 않고 내부 코드도 컴파일 에러임, 확인 후 제거
//    @Override
//    public long addContentData(ContentDTO dto) {
//        Content content = Content.builder()
//                .name(dto.getName()).description(dto.getDescription()).contentType(dto.getContentType()).url(dto.getUrl()).text(dto.getText())
//                .filePath(dto.getFilePath()).thumbFilePath(dto.getThumbFilePath()).sec(dto.getSec()).registerDate(now()).fileExtension("자막").build();
//        return contentsRepository.save(content).getId();
//    }
  
    @Override
    public void deleteContent(Long id) {
        Optional<Content> contentOptional = contentRepository.findById(id);
        if (contentOptional.isPresent()) {
            String savedPath = contentOptional.get().getSavedPath().substring("/upload".length());
            String fileName = contentOptional.get().getFileName();
            String thumbnailPath = contentOptional.get().getThumbnailPath();

            if(thumbnailPath != null && fileName != null){
                File file = new File(uploadPath + savedPath + "/" + fileName);
                File thumbnailFile = new File(uploadPath + thumbnailPath.substring("/upload".length()));
                if (thumbnailFile.exists()) {
                    file.delete();
                    thumbnailFile.delete();
                }
            } else {
                File file = new File(uploadPath + savedPath + "/" + fileName);
                if (file.exists()) {
                    file.delete();
                }
            }

            contentRepository.deleteById(id);
        }
    }

    @Override
    public void updateContent(MultipartFile image, ContentDTO dto) throws IOException {
        Optional<Content> contentOptional = contentRepository.findById(dto.getId());
        if (contentOptional.isPresent()) {
            Content content = contentOptional.get();
            content.setSec(dto.getSec());
            content.setDescription(dto.getDescription());
            content.setText(dto.getText());
            content.setRegisterDate(now());
            contentRepository.save(content);
            log.info("image is empty");
        }
    }

    @Override
    public List<ContentDTO> getMp3TypeContentDto() {
        return contentRepository.findByType(MP3_TYPE).stream().map(content -> new ContentDTO(content)).collect(Collectors.toList());
    }

    public ContentDTO entityToDTO(Content content) {
        return new ContentDTO(content);
    }

    public String setType(String type) {
        String subtitle;
        switch (type) {
            case "1":
                subtitle = "전체화면";
                break;
            case "2":
                subtitle = "가로2분할";
                break;
            case "3":
                subtitle = "세로2분할";
                break;
            default:
                subtitle = "3분할";
                break;
        }
        return subtitle;
    }

    public String setPart(String value) {
        String part;
        switch (value) {
            case "option1value":
                part = "영역1 컨텐츠";
                break;
            case "option2value":
                part = "영역2 컨텐츠";
                break;
            case "option3value":
                part = "영역3 컨텐츠";
                break;
            default:
                part = "";
                break;
        }
        return part;
    }

    @Override
    public Page<ContentDTO> getContentSearchList(String searchKeyword, Pageable pageable) {
        return contentRepository.findByTitleContaining(searchKeyword, pageable);
    }

    @Override
    public ContentWrapper<byte[]> getImageData(long imageContentId) {
        Optional<Content> contentOptional = contentRepository.findById(imageContentId);

        if (contentOptional.isEmpty() || !contentOptional.get().getType().equals(IMAGE_TYPE)) {
            throw new IllegalArgumentException("Content is not exist or not image type");
        }

        Content content = contentOptional.get();
        String path = content.getSavedPath() + "/" + content.getFileName();

        if (path == null) {
            throw new IllegalArgumentException("Content path is null");
        }

        return this.getImageData(path);
    }

    @Override
    public ContentWrapper<byte[]> getVideoThumbnail(long videoContentId) {
        Optional<Content> contentOptional = contentRepository.findById(videoContentId);

        if (contentOptional.isEmpty() || !contentOptional.get().getType().equals(VIDEO_TYPE)) {
            throw new IllegalArgumentException("Content is not exist or not video type");
        }

        String thumbnailPath = contentOptional.get().getThumbnailPath();

        if (thumbnailPath == null) {
            throw new IllegalArgumentException("Content thumbnail path is null");
        }

        return this.getImageData(thumbnailPath);
    }

    private ContentWrapper<byte[]> getImageData(String path) {
        try {
            File file = new File(path);
            byte[] data = Files.readAllBytes(file.toPath());
            String contentType = this.getContentType(path);

            return new ContentWrapper<>(data, contentType);

        } catch (IOException e) {
            log.error("Failed to read file. path: {}", path, e);
            throw new IllegalArgumentException("File is not exist");
        }
    }

    /**
     * 파일 확장자로부터 Content-Type을 결정하는 헬퍼 메서드
     * @param filePath 파일 경로
     * @return Content-Type 문자열
     */
    private String getContentType(String filePath) {
        String extension = getFileExtension(filePath).toLowerCase();

        switch (extension) {
            case "jpg":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "gif":
                return "image/gif";
            case "webp":
                return "image/webp";
            case "svg":
                return "image/svg+xml";
            case "bmp":
                return "image/bmp";
            case "ico":
                return "image/x-icon";
            default:
                return null; // 지원하지 않는 이미지 형식
        }
    }

    /**
     * 파일 확장자를 추출하는 헬퍼 메서드
     * @param fileName 파일명
     * @return 확장자
     */
    private String getFileExtension(String fileName) {
        int lastDotIndex = fileName.lastIndexOf(".");
        if (lastDotIndex == -1) {
            return "";
        }
        return fileName.substring(lastDotIndex + 1);
    }
}
