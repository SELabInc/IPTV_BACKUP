package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.PointOfContactDTO;
import com.selab.iptv.model.entity.PointOfContact;
import com.selab.iptv.repository.PointOfContactRepository;
import com.selab.iptv.service.PointOfContactService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PointOfContactServiceImpl implements PointOfContactService {

    private final PointOfContactRepository pointOfContactRepository;
    private static final ModelMapper modelMapper = new ModelMapper();

    static {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
    }

    public static PointOfContactDTO entityToDto(PointOfContact pointOfContact) {
        return modelMapper.map(pointOfContact, PointOfContactDTO.class);
    }

    @Override
    public Page<PointOfContactDTO> getAllBroadCasting(Pageable pageable) {
        return pointOfContactRepository.findAll(pageable).map(PointOfContactServiceImpl::entityToDto);
    }

    @Override
    public Page<PointOfContactDTO> getSearchBroadCasting(String searchKeyword, Pageable pageable) {
        Page<PointOfContact> broadcastingList  = pointOfContactRepository.findByPointOfContactNameContaining(searchKeyword, pageable);
        return broadcastingList.map(PointOfContactServiceImpl::entityToDto);
    }

    @Override
    public void add(PointOfContactDTO dto) {
        PointOfContact broadcastingList = modelMapper.map(dto, PointOfContact.class);
        broadcastingList.setRegisterDate(LocalDateTime.now());
        Long broadcastingId = pointOfContactRepository.save(broadcastingList).getId();

    }

}
