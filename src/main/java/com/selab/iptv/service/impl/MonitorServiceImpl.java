package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.MonitorDTO;
import com.selab.iptv.model.bean.PointOfContactDTO;
import com.selab.iptv.model.entity.Monitor;
import com.selab.iptv.model.entity.PointOfContact;
import com.selab.iptv.repository.BroadcastServerRepository;
import com.selab.iptv.repository.MonitorRepository;
import com.selab.iptv.service.MonitorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;


import javax.persistence.criteria.Predicate;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class MonitorServiceImpl implements MonitorService {
    private static final ModelMapper modelMapper = new ModelMapper();
    private final MonitorRepository monitorRepository;

    static {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
    }

    public static MonitorDTO entityToDto(Monitor monitor) {
        return modelMapper.map(monitor, MonitorDTO.class);
    }

    @Override
    public MonitorDTO getMonitor(Long terminalId) {
        Monitor monitor = monitorRepository.findByTerminalId(terminalId);
        return entityToDto(monitor);
    }

    @Override
    public List<Monitor> getMonitor() {
        return monitorRepository.findAll();
    }

    @Override
    public Page<MonitorDTO> getFindAll(Pageable pageable) {
        return monitorRepository.findAll(pageable).map(MonitorServiceImpl::entityToDto);
    }

    @Override
    public Page<MonitorDTO> getSearchMonitorList(String searchKeyword, Pageable pageable) {
        Page<Monitor> monitorList = monitorRepository.findAll((Specification<Monitor>) (root, query, criteriaBuilder) -> {
            Predicate predicate = criteriaBuilder.conjunction();
            if (searchKeyword != null && !searchKeyword.isEmpty()) {
                String likeSearchKeyword = "%" + searchKeyword + "%";
                try {
                    Integer numericKeyword = Integer.parseInt(searchKeyword);
                    predicate = criteriaBuilder.or(
                            criteriaBuilder.equal(root.get("led1"), numericKeyword),
                            criteriaBuilder.equal(root.get("led2"), numericKeyword)
                    );
                } catch (NumberFormatException e) {
                    predicate = criteriaBuilder.or(
                            criteriaBuilder.like(root.get("tvStatus"), likeSearchKeyword),
                            criteriaBuilder.like(root.get("scheduleName"), likeSearchKeyword),
                            criteriaBuilder.equal(root.get("status"), Boolean.parseBoolean(searchKeyword))
                    );
                }
            }
            return predicate;
        }, pageable);
        return monitorList.map(MonitorServiceImpl::entityToDto);
    }
}
